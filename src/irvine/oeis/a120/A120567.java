package irvine.oeis.a120;

import irvine.oeis.gf.ShiftedCompositionSum;

/**
 * A120567 G.f. A(x) satisfies: A(x) = x + x*A(x) + x^2*A(A(x)) + x^3*A(A(A(x))) + ...
 * @author Gregory Morse
 */
public class A120567 extends ShiftedCompositionSum {

  /** Construct the sequence. */
  public A120567() {
    super(0);
  }
}
