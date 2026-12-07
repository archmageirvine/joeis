package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A213009 G.f. A(x) satisfies: A(A(x)) = x+x^2 + x*A(A(A(A(x)))).
 * @author Gregory Morse
 */
public class A213009 extends CompositionEquation {

  /** Construct the sequence. */
  public A213009() {
    super(1, 1, 1, 4, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 2, SQ.subtract(SQ.add(SQ.add(SQ.x(), SQ.pow(SQ.x(), 2)), SQ.multiply(SQ.x(), iterate(4))),
      iterate(2)));
  }
}
