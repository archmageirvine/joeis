package irvine.oeis.a176;

import irvine.oeis.gf.RationalSubstitutionProductSequence;

/**
 * A176201 G.f. satisfies A(x)/A(x^2) = (1 + 9x + 9x^2 + 9x^3 + ...).
 * @author Gregory Morse
 */
public class A176201 extends RationalSubstitutionProductSequence {

  /** Construct the sequence. */
  public A176201() {
    super(2, new long[] {1, 8}, new long[] {1, -1});
  }
}
