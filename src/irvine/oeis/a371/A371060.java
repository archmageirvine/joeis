package irvine.oeis.a371;

import irvine.oeis.GreedyDigitWindow;

/**
 * A371060 Lexicographically earliest sequence of distinct terms such that every triple of successive digits (seen as side lengths) can form a triangle.
 * @author Gregory Morse
 */
public class A371060 extends GreedyDigitWindow {

  /** Construct the sequence. */
  public A371060() {
    super(3, false, false);
  }

  @Override
  protected boolean accept(final String window) {
    if (window.length() < 3) {
      return true;
    }
    final int a = window.charAt(0) - '0';
    final int b = window.charAt(1) - '0';
    final int c = window.charAt(2) - '0';
    return Math.abs(a - b) < c && c < a + b;
  }
}
