package irvine.oeis.a228;

import irvine.oeis.GreedyDigitWindow;

/**
 * A228326 Start with 0. Successive digits in the sequence must differ by 1. Adjoin the smallest number not yet in the sequence.
 * @author Gregory Morse
 */
public class A228326 extends GreedyDigitWindow {

  private final int mDifference;

  /**
   * Construct the sequence.
   * @param difference required absolute difference between adjacent digits
   * @param zero whether to begin with zero
   */
  protected A228326(final int difference, final boolean zero) {
    super(2, zero, false);
    mDifference = difference;
  }

  /** Construct the sequence. */
  public A228326() {
    this(1, true);
  }

  @Override
  protected boolean accept(final String window) {
    return window.length() < 2 || Math.abs(window.charAt(0) - window.charAt(1)) == mDifference;
  }
}
