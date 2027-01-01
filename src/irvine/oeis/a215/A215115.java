package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.triangle.IterationRootSequence;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A215115 G.f. A(x) satisfies: A(A(A(x))) = G(x) where G(x) = x + 2*x^2 + x*G(G(G(x))) is the g.f. of A215114.
 * @author Gregory Morse
 */
public class A215115 extends IterationRootSequence {

  private static IterationTransformTriangle.RootChooser root(final int order) {
    // G = x + (order-1)*x^2 + x*G^(order), with compositional powers.
    final IterationTransformTriangle target = new IterationTransformTriangle(1,
      (n, iterate) -> n == 2 ? Z.valueOf(order) : iterate.apply(order, n - 1));
    return (n, iterate) -> target.rootCoefficient(n).subtract(iterate.apply(order, n)).divide(order);
  }

  protected A215115(final int order) {
    super(root(order));
  }

  /** Construct the sequence. */
  public A215115() {
    this(3);
  }
}
