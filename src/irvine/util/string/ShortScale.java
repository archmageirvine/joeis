package irvine.util.string;

/**
 * US English short-scale names through vigintillion.
 * @author Gregory Morse
 */
public final class ShortScale {

  private ShortScale() { }

  private static final String[] SCALE = {
    "", "thousand", "million", "billion", "trillion", "quadrillion", "quintillion",
    "sextillion", "septillion", "octillion", "nonillion", "decillion", "undecillion",
    "duodecillion", "tredecillion", "quattuordecillion", "quindecillion", "sexdecillion",
    "septendecillion", "octodecillion", "novemdecillion", "vigintillion"
  };

  private static final int[] LENGTH = new int[1000];
  static {
    for (int k = 1; k < LENGTH.length; ++k) {
      LENGTH[k] = English.SINGLETON.toRawText(k).length();
    }
  }

  /**
   * Number of letters contributed by a block of three digits.
   * @param block value from 0 to 999
   * @param position index of the block, starting with 0 for units
   * @return letter count
   */
  public static int letters(final int block, final int position) {
    if (position >= SCALE.length) {
      throw new UnsupportedOperationException();
    }
    return block == 0 ? 0 : LENGTH[block] + SCALE[position].length();
  }
}
