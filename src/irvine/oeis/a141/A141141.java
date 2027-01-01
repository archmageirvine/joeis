package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A141141 The main diagonal in the table of coefficients of iterations of G(x), where G(x) = x + x*G(G(x)) = g.f. of A030266.
 * @author Gregory Morse
 */
public class A141141 extends Sequence1 {

  private final IterationTransformTriangle mTable = new IterationTransformTriangle(1, (n, iterate) -> iterate.apply(2, n - 1));
  private int mN = 0;

  @Override
  public Z next() {
    return mTable.iterationCoefficient(++mN, mN);
  }
}
