package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A177409 G.f. satisfies: x = A(x) - A(x)^2 - A(A(x))^2.
 * @author Gregory Morse
 */
public class A177409 extends CompositionEquation {

  /** Construct the sequence. */
  public A177409() {
    super(1, 1, 1, 2, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, -1, SQ.subtract(SQ.subtract(SQ.subtract(iterate(1), SQ.pow(iterate(1), 2)),
      SQ.pow(iterate(2), 2)), SQ.x()));
  }
}
