package irvine.oeis.a181;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A181937 Andr\u00e9 numbers. Square array A(n,k), n&gt;=2, k&gt;=0, read by antidiagonals upwards, A(n,k) = n-alternating permutations of length k.
 * @author Gregory Morse
 */
public class A181937 extends MemoryFunctionInt2Sequence<Z> {

  private int mN = -1;
  private int mK = 0;

  /**
   * Construct an array of generalized Andre numbers.
   * @param offset sequence offset
   */
  protected A181937(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A181937() {
    this(0);
  }

  @Override
  protected Z compute(final int m, final int k) {
    // Inclusion-exclusion on missing descents at multiples of m.
    if (k <= m || m == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    boolean add = true;
    for (int j = m; j < k; j += m) {
      sum = sum.signedAdd(add, Binomial.binomial(k, j).multiply(get(m, k - j)));
      add = !add;
    }
    return sum.signedAdd(add, Z.ONE);
  }

  /**
   * Return an entry on an antidiagonal.
   * @param n antidiagonal index starting at zero
   * @param k position starting at zero
   * @return array entry
   */
  protected Z entry(final int n, final int k) {
    return get(n - k + 2, k);
  }

  @Override
  public Z next() {
    if (mK > mN) {
      ++mN;
      mK = 0;
    }
    return entry(mN, mK++);
  }
}
