package irvine.oeis.a173;

import irvine.oeis.gf.RationalSubstitutionProductSequence;

/**
 * A173283 A(x) satisfies A005408(x) = A(x)/A(x^2), A005408 = odd numbers.
 * @author Gregory Morse
 */
public class A173283 extends RationalSubstitutionProductSequence {

  /** Construct the sequence. */
  public A173283() {
    super(2, new long[] {1, 1}, new long[] {1, -2, 1});
  }
}
