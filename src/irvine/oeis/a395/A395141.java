package irvine.oeis.a395;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A395141 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = (2*n)! * [x^(2*n)] C(x)^k and C(x) satisfies C(x) = cosh( Integral C(x)^3 dx ).
 * @author Gregory Morse
 */
public class A395141 extends AntidiagonalSequence {

  protected A395141(final int power) {
    super(0, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n == 0) {
          return Z.ONE;
        }
        if (k == 0) {
          return Z.ZERO;
        }
        // C' = C^power * sinh(u), where C=cosh(u) and u'=C^power.
        final int j = k + power;
        return get(n - 1, j + power).multiply(j)
          .subtract(get(n - 1, j + power - 2).multiply(j - 1)).multiply(k);
      }
    });
  }

  /** Construct the sequence. */
  public A395141() {
    this(3);
  }
}
