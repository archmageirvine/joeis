package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A177751 G.f. satisfies: A(A(A(A(x)))) = A(A(A(x))) + x^2.
 * @author Gregory Morse
 */
public class A177751 extends CompositionEquation {

  /** Construct the sequence. */
  public A177751() {
    super(1, 1, 1, 4, false, 1);
  }

  @Override
  protected Z determine(final int n) {
    return solve(n, 1, SQ.subtract(SQ.add(iterate(3), SQ.pow(SQ.x(), 2)), iterate(4)));
  }
}
