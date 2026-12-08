package irvine.oeis.a177;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A177749 G.f. satisfies: A(A(A(x))) = (1 + A(x))^2 - (1+x).
 * @author Gregory Morse
 */
public class A177749 extends CompositionEquation {

  /** Construct the sequence. */
  public A177749() {
    super(1, 1, 1, 3, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 1, SQ.subtract(SQ.subtract(SQ.pow(SQ.add(SQ.monomial(new Q(1), 0), iterate(1)), 2),
      SQ.add(SQ.monomial(new Q(1), 0), SQ.x())), iterate(3)));
  }
}
