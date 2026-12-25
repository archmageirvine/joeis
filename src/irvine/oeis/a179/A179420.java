package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A179420 E.g.f. A(x) satisfies: A(A(x)) = x*A'(x) with A(0)=0, A'(0)=1, A''(0)=2.
 * @author Gregory Morse
 */
public class A179420 extends CompositionEquation {

  @Override
  protected Z determine(final int n) {
    return n == 2 ? Z.TWO : coefficient(2, n).divide(n - 2);
  }

  /** Construct the sequence. */
  public A179420() {
    super(0, 0, 1, 2, true, 1);
  }
}
