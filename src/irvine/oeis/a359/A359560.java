package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A359560 a(n) is the permanent of an n X n Hermitian Toeplitz matrix whose first row consists of 1, 2*i, ..., n*i, where i denotes the imaginary unit.
 * @author Gregory Morse
 */
public class A359560 extends Sequence0 {

  private final boolean mReverse;
  private int mN = -1;

  protected A359560(final boolean reverse) {
    mReverse = reverse;
  }

  /** Construct the sequence. */
  public A359560() {
    this(false);
  }

  // Expand the permanent by the last row of each column subset.
  // Entries are either real or purely imaginary.
  protected static Z permanent(final int[] row) {
    final int n = row.length;
    if (n >= Integer.SIZE - 1) {
      throw new UnsupportedOperationException();
    }
    final Z[] re = new Z[1 << n];
    final Z[] im = new Z[re.length];
    re[0] = Z.ONE;
    im[0] = Z.ZERO;
    for (int mask = 1; mask < re.length; ++mask) {
      final int i = Integer.bitCount(mask) - 1;
      Z x = Z.ZERO;
      Z y = Z.ZERO;
      for (int s = mask; s != 0; s &= s - 1) {
        final int prev = mask ^ Integer.lowestOneBit(s);
        final int delta = Integer.numberOfTrailingZeros(s) - i;
        if (delta == 0) {
          x = x.add(re[prev].multiply(row[0]));
          y = y.add(im[prev].multiply(row[0]));
        } else {
          final int b = delta > 0 ? row[delta] : -row[-delta];
          x = x.subtract(im[prev].multiply(b));
          y = y.add(re[prev].multiply(b));
        }
      }
      re[mask] = x;
      im[mask] = y;
    }
    return re[re.length - 1];
  }

  @Override
  public Z next() {
    final int[] row = new int[++mN];
    for (int j = 0; j < mN; ++j) {
      row[j] = mReverse ? mN - j : j + 1;
    }
    return permanent(row);
  }
}
