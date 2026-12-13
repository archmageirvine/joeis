package irvine.oeis.a379;

import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a065.A065621;
import irvine.oeis.triangle.LambdaArray;

/**
 * A379221 Square array A(n, k) = A048720(A065621(sigma((2n-1)^2)), sigma((2k-1)^2)), read by falling antidiagonals, (1,1), (1,2), (2,1), (1,3), (2,2), (3,1), etc.
 * @author Gregory Morse
 */
public class A379221 extends LambdaArray {

  private static final A065621 MULTIPLIERS = new A065621();

  private static final class Sigma extends MemoryFunction1<Z> {
    @Override
    protected Z compute(final int n) {
      return Functions.SIGMA1.z(Z.valueOf(2L * n - 1).square());
    }

    private Z term(final int n, final int k) {
      return BinaryPolynomial.multiply(MULTIPLIERS.a(get(n)), get(k));
    }
  }

  /** Construct the sequence. */
  public A379221() {
    super(1, 1, 1, -1, new Sigma()::term);
  }
}
