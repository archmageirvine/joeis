package irvine.oeis.a302;

import irvine.oeis.GreedyDigitWindow;

/**
 * A302173 Lexicographically first sequence of distinct terms such that any set of three successive digits can be reordered as {d, d+1, d+2}, d being the smallest of the three digits.
 * @author Gregory Morse
 */
public class A302173 extends GreedyDigitWindow {

  private final int mSize;

  /**
   * Construct the sequence.
   * @param width number of successive distinct digits
   * @param consecutive require consecutive values and start with zero
   */
  protected A302173(final int width, final boolean consecutive) {
    super(width, consecutive, false);
    mSize = consecutive ? width : 10;
  }

  /** Construct the sequence. */
  public A302173() {
    this(3, true);
  }

  @Override
  protected boolean accept(final String window) {
    int mask = 0;
    for (int k = 0; k < window.length(); ++k) {
      mask |= 1 << (window.charAt(k) - '0');
    }
    final int span = Integer.SIZE - Integer.numberOfLeadingZeros(mask) - Integer.numberOfTrailingZeros(mask);
    return Integer.bitCount(mask) == window.length() && span <= mSize;
  }
}
