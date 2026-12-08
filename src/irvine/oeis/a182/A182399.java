package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A182399 G.f. A(x) satisfies: A(A(x)) - A(A(x))^2 = x + x^2.
 * @author Gregory Morse
 */
public class A182399 extends CompositionEquation {

  /** Construct the sequence. */
  public A182399() {
    super(1, 1, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.add(SQ.x(), SQ.pow(SQ.x(), 2)), SQ.subtract(iterate(2), SQ.pow(iterate(2),
      2))));
  }
}
