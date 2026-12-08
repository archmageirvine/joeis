package irvine.oeis.a154;

import irvine.oeis.gf.ShiftedCompositionSum;

/**
 * A154259 G.f. A(x) satisfies: A(x) = x + 2*x*A(x) + 3*x^2*A(A(x)) + 4*x^3*A(A(A(x))) + ...
 * @author Gregory Morse
 */
public class A154259 extends ShiftedCompositionSum {

  /** Construct the sequence. */
  public A154259() {
    super(1);
  }
}
