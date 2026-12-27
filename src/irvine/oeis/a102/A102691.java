package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A102691 Least n-expodigital number (i.e., numbers m such that m^n has exactly n decimal digits).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A102691 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param count count rather than return the smallest base
   */
  protected A102691(final boolean count) {
    super(1, FINITE, new Z[0]);
    // The lower bound 10^((n-1)/n) increases, so stop once it exceeds 9.
    int m = 0;
    for (int n = 1; m < 10; ++n) {
      while (m < 10 && Z.valueOf(m).pow(n).toString().length() < n) {
        ++m;
      }
      if (m < 10) {
        add(Z.valueOf(count ? 10 - m : m));
      }
    }
  }

  /** Construct the sequence. */
  public A102691() {
    this(false);
  }
}
