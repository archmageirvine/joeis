package irvine.oeis.a394;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A394320 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = (2*n)! * [x^(2*n)] (f(x)^k + f(-x)^k)/2 and f(x) = 1/(cos(x) + sin(x)).
 * @author Gregory Morse
 */
public class A394320 extends AntidiagonalSequence {

  protected A394320(final int scale, final int sign) {
    super(0, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n == 0) {
          return Z.ONE;
        }
        if (k == 0) {
          return Z.ZERO;
        }
        // For f=1/g, g double prime =sign*g and (g')^2-sign*g^2=scale.
        // Differentiate f^k twice and evaluate at zero.
        return get(n - 1, k + 2).multiply(scale * (k + 1L))
          .add(get(n - 1, k).multiply((long) sign * k)).multiply(k);
      }
    });
  }

  /** Construct the sequence. */
  public A394320() {
    this(2, -1);
  }
}
