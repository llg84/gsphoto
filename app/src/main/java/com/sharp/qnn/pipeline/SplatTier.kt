package com.sharp.qnn.pipeline

/**
 * 生成档位。
 *
 * 档位只描述 SHARP 推理产物：当前只有 FULL 一档完整推理 + 透明度剪枝 + 统计离群剔除。
 * 点数简化（GaussSimplify 的 kNN 合并）在 [PipelineManager] 末尾按 `plySettings.plyMergeRatio`
 * 单独执行（默认 0.5，约把 110 万点合并到 55~59 万），不属于档位本身。
 *
 * 点数简化定稿：真机对比 0.5（约 55~59 万）帧率/流畅度明显改善且画质可接受；0.3（约 33 万）偏糊不采用。
 * 更早的空洞率实测备注：110 万→59 万在横移超过遮挡视差后空洞率无明显优势
 * （0.37m 视差 2.50% vs 2.69%，1.11m 视差 29.4% vs 30.1%），大景深场景合并还可能把
 * 0.5% 视差空洞从 0.000% 推到 0.444%；如后续追求极致画质可再评估关闭合并（mergeRatio=1.0）。
 */
enum class SplatTier(
    val key: String,
    val label: String,
    val description: String,
) {
    /** 完整点云：110 万点 / 62MB，约 16 秒。 */
    FULL("full", "标准", "约 16 秒，110 万点"),
    ;

    companion object {
        fun fromKey(key: String?): SplatTier = entries.firstOrNull { it.key == key } ?: FULL
    }
}
