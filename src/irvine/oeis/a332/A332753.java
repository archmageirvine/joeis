package irvine.oeis.a332;

import irvine.oeis.gf.SubstitutionSumSequence;

/**
 * A332753 G.f. A(x) satisfies: A(x) = x * (1 + A(x) + A(x^2)^2 + A(x^3)^3 + ...).
 * @author Gregory Morse
 */
public class A332753 extends SubstitutionSumSequence {

  /** Construct the sequence. */
  public A332753() {
    super(false);
  }
}
