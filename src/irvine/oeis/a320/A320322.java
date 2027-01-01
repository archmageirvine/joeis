package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A320322 Number of integer partitions of n whose product is a perfect power.
 * @author Gregory Morse
 */
public class A320322 extends Sequence0 {

  private final boolean mEqualOmega;
  private final Z mEmpty;
  private int mN = -1;

  protected A320322(final boolean equalOmega, final Z empty) {
    mEqualOmega = equalOmega;
    mEmpty = empty;
  }

  /** Construct the sequence. */
  public A320322() {
    this(false, Z.ONE);
  }

  protected boolean accept(final int[] powers) {
    int gcd = 0;
    for (final int e : powers) {
      gcd = Functions.GCD.i(gcd, e);
      if (gcd == 1) {
        return false;
      }
    }
    return gcd > 1;
  }

  @Override
  public Z next() {
    ++mN;
    if (mN == 0) {
      return mEmpty;
    }
    final int[] omega = new int[mN + 1];
    if (mEqualOmega) {
      for (int k = 1; k <= mN; ++k) {
        omega[k] = Functions.BIG_OMEGA.i(k);
      }
    }
    final int[] powers = new int[mN + 1];
    return IntegerPartition.count(mN, p -> {
      if (mEqualOmega) {
        for (final int k : p) {
          if (omega[k] != omega[p[0]]) {
            return false;
          }
        }
      }
      java.util.Arrays.fill(powers, 0);
      for (int k : p) {
        for (int d = 2; d <= k / d; ++d) {
          while (k % d == 0) {
            ++powers[d];
            k /= d;
          }
        }
        if (k > 1) {
          ++powers[k];
        }
      }
      return accept(powers);
    });
  }
}
