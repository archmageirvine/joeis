package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A193264 E.g.f. A(x) satisfies: A(A(A(x))) = 2*x*A'(x) - A(x), where A(x) = Sum_{n&gt;=1} a(n)*x^n/n!, with a(1)=1, a(2)=2.
 * @author Gregory Morse
 */
public class A193264 extends CompositionEquation {

  @Override
  protected Z determine(final int n) {
    return n == 2 ? Z.TWO : coefficient(3, n).divide(2L * n - 4);
  }

  /** Construct the sequence. */
  public A193264() {
    super(1, 1, 1, 3, true, 1);
  }
}
