package net.radstevee.packed.core.pack

/**
 * Represents a pack format/version.
 */
public object PackFormat {
  /** Minecraft 1.6.1 until 1.8.9 */
  public const val V1_6_1_TO_1_8_9: Double = 1.0

  /** Minecraft 1.9 until 1.10.2 */
  public const val V1_9_TO_1_10_2: Double = 2.0

  /** Minecraft 1.11 until 1.12.2 */
  public const val V1_11_TO_1_12_2: Double = 3.0

  /** Minecraft 1.13 until 1.14.4 */
  public const val V1_13_TO_1_14_4: Double = 4.0

  /** Minecraft 1.15 until 1.16.1 */
  public const val V1_15_TO_1_16_1: Double = 5.0

  /** Minecraft 1.16.2 until 1.16.5 */
  public const val V1_16_2_TO_1_16_5: Double = 6.0

  /** Minecraft 1.17 until 1.17.1 */
  public const val V1_17_TO_1_17_1: Double = 7.0

  /** Minecraft 1.18 until 1.18.2 */
  public const val V1_18_TO_1_18_2: Double = 8.0

  /** Minecraft 1.19 until 1.19.2 */
  public const val V1_19_TO_1_19_2: Double = 9.0

  /** Minecraft 1.19.3 */
  public const val V1_19_3: Double = 12.0

  /** Minecraft 1.19.4 */
  public const val V1_19_4: Double = 13.0

  /** Minecraft 1.20 until 1.20.1 */
  public const val V1_20_TO_1_20_1: Double = 15.0

  /** Minecraft 1.20.2 */
  public const val V1_20_2: Double = 18.0

  /** Minecraft 1.20.3 until 1.20.4 */
  public const val V1_20_3_TO_1_20_4: Double = 22.0

  /** Minecraft 1.20.5 until 1.20.6 */
  public const val V1_20_5_TO_1_20_6: Double = 32.0

  /** Minecraft 1.21 until 1.21.1 */
  public const val V1_21_TO_1_21_1: Double = 34.0

  /** Minecraft 1.21.2 */
  public const val V1_21_2: Double = 42.0

  /** Minecraft 1.21.4 */
  public const val V1_21_4: Double = 46.0

  /** Minecraft 1.21.5 */
  public const val V1_21_5: Double = 55.0

  /** Minecraft 1.21.6 */
  public const val V1_21_6: Double = 63.0

  /** Minecraft 1.21.7 until 1.21.8 */
  public const val V1_21_7_TO_1_21_8: Double = 64.0

  /** Minecraft 1.21.9 until 1.21.10 */
  public const val V1_21_9_TO_1_21_10: Double = 69.0

  /** Minecraft 1.21.11 */
  public const val V1_21_11: Double = 75.0

  /** Minecraft 26.1.2 */
  public const val V26_1_2: Double = 101.1

  /** Minecraft 26.2 */
  public const val V26_2: Double = 107.1

  /** Minecraft 26.3 */
  public const val V26_3: Double = 121.0

  /** Minecraft 26.4 */
  public const val V26_4: Double = 129.0

  /** The latest version at the time of updating packed. May not always be up-to-date. */
  public const val LATEST: Double = V26_4
}
