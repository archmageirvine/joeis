package irvine.oeis.a395;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A395148 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = (2*n)! * [x^(2*n)] 1/(1 - x^2)^(k/2).
 * @author Gregory Morse
 */
public class A395148 extends AntidiagonalSequence {

  protected A395148(final int square, final int quadratic) {
    super(0, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n == 0) {
          return Z.ONE;
        }
        if (k == 0) {
          return Z.ZERO;
        }
        // For (1+2*b*x+c*x^2)^(-k/2), store odd derivatives divided by -b.
        Z even = Z.ONE;
        Z odd = Z.ZERO;
        for (long j = 0; j < 2L * n; j += 2) {
          odd = even.multiply(2 * j + k).subtract(odd.multiply(quadratic * j * (j + k - 1)));
          even = odd.multiply(square * (2 * j + k + 2)).subtract(even.multiply(quadratic * (j + 1) * (j + k)));
        }
        return even;
      }
    });
  }

  /** Construct the sequence. */
  public A395148() {
    this(0, -1);
  }
}
