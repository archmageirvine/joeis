package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.oeis.GreedyDigitWindow;

/**
 * A371182 Lexicographically earliest strictly increasing sequence of positive integers in which every triple of consecutive digits contains only one pair that is not coprime.
 * @author Gregory Morse
 */
public class A371182 extends GreedyDigitWindow {

  /**
   * Construct the sequence.
   * @param increasing require increasing terms
   */
  protected A371182(final boolean increasing) {
    super(3, false, increasing);
  }

  /** Construct the sequence. */
  public A371182() {
    this(true);
  }

  @Override
  protected boolean accept(final String window) {
    if (window.length() < 3) {
      return true;
    }
    int count = 0;
    for (int k = 0; k < 3; ++k) {
      if (Functions.GCD.i(window.charAt(k) - '0', window.charAt((k + 1) % 3) - '0') != 1) {
        ++count;
      }
    }
    return count == 1;
  }
}
