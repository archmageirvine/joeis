package irvine.oeis.a399;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A399164 Number of fixed point free involutions in S_{2n} (or perfect matchings on [2n]) which avoid the patterns {123, 132, 321}.
 * O.g.f.: (1 - 3*x - 3*x^2 + 2*x^3)/(1 - 4*x - 2*x^2 + 4*x^3 - x^4).
 * @author Gregory Morse
 */
public class A399164 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A399164() {
    super(0, new long[] {1, -3, -3, 2}, new long[] {1, -4, -2, 4, -1});
  }
}
