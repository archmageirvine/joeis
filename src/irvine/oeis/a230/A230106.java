package irvine.oeis.a230;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A230106 Number of m such that m + (product of nonzero digits of m) equals n.
 * @author Gregory Morse
 */
public class A230106 extends AbstractSequence {

  private static final int DECIMAL_BLOCK = 10000;
  private static final int[] PRODUCTS = new int[DECIMAL_BLOCK];
  private static final int PAGE_BITS = 12;
  private static final int PAGE_SIZE = 1 << PAGE_BITS;
  private static final int PAGE_MASK = PAGE_SIZE - 1;

  static {
    PRODUCTS[0] = 1;
    for (int k = 1; k < PRODUCTS.length; ++k) {
      PRODUCTS[k] = Functions.DIGIT_NZ_PRODUCT.i(10, k);
    }
  }

  private final Map<Long, int[]> mPending = new HashMap<>();
  private long mN;

  /** Construct the sequence. */
  public A230106() {
    this(0);
  }

  /**
   * Construct the census beginning at zero or one.
   * @param offset initial index
   */
  protected A230106(final int offset) {
    super(offset);
    mN = offset - 1;
  }

  private static long product(long n) {
    long p = 1;
    while (n >= DECIMAL_BLOCK) {
      p *= PRODUCTS[(int) (n % DECIMAL_BLOCK)];
      n /= DECIMAL_BLOCK;
    }
    return p * PRODUCTS[(int) n];
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    // Every positive input maps strictly forward. Once n is reached,
    // all preimages of n have already been visited.
    final long target = Math.addExact(mN, product(mN));
    ++mPending.computeIfAbsent(target >>> PAGE_BITS, k -> new int[PAGE_SIZE])[(int) target & PAGE_MASK];
    final long key = mN >>> PAGE_BITS;
    final int index = (int) mN & PAGE_MASK;
    final int[] page = index == PAGE_MASK ? mPending.remove(key) : mPending.get(key);
    return page == null ? Z.ZERO : Z.valueOf(page[index]);
  }
}
