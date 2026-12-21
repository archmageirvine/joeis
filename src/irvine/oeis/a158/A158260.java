package irvine.oeis.a158;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A158260 a(n) = coefficient of x^n in the [2^(n-2)]-th iteration of x+x^2 for n&gt;=2.
 * @author Gregory Morse
 */
public class A158260 extends MemoryFunctionInt2Sequence<Z> {

  private int mN;

  /**
   * Construct a sequence of coefficients of iterates of x+x^2.
   * @param offset first index
   */
  protected A158260(final int offset) {
    super(offset);
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A158260() {
    this(2);
  }

  @Override
  protected Z compute(final int n, final int j) {
    // [x^n] (T-I)^j x, where T substitutes x+x^2.
    if (j == 0) {
      return n == 1 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int k = Math.max(j, (n + 1) / 2); k < n; ++k) {
      sum = sum.add(Binomial.binomial(k, n - k).multiply(get(k, j - 1)));
    }
    return sum;
  }

  protected Z coeff(final int n, final Z iterations) {
    Z sum = Z.ZERO;
    Z binomial = Z.ONE;
    for (int j = 0; j < n && !binomial.isZero(); ++j) {
      sum = sum.add(binomial.multiply(get(n, j)));
      binomial = binomial.multiply(iterations.subtract(j)).divide(j + 1);
    }
    return sum;
  }

  protected Z term(final int n) {
    return coeff(n, Z.ONE.shiftLeft(n - 2));
  }

  @Override
  public Z next() {
    return term(++mN);
  }
}
