package irvine.oeis.a401;

import irvine.oeis.gf.SubstitutionSumSequence;

/**
 * A401562 G.f. A(x) satisfies: A(x) = x + A(A(x^2)) + A(A(x^3)) + A(A(x^4)) + ...
 * @author Gregory Morse
 */
public class A401562 extends SubstitutionSumSequence {

  /** Construct the sequence. */
  public A401562() {
    super(true);
  }
}
