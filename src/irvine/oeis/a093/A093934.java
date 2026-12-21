package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A093934 Number of equivalence classes of unlabeled tournaments with n signed nodes.
 * @author Gregory Morse
 */
public class A093934 extends Sequence0 {

  private final boolean mSigned;
  private final boolean mLcm;
  private int mN = -1;

  /** Construct the sequence. */
  public A093934() {
    this(true, false);
  }

  /**
   * Construct a tournament sum over odd cycle lengths.
   * @param signed allow a sign on each vertex
   * @param lcm replace the gcd in the exponent by the lcm
   */
  protected A093934(final boolean signed, final boolean lcm) {
    mSigned = signed;
    mLcm = lcm;
  }

  private long exponent(final int[] p) {
    long sum = mSigned ? p.length : 0;
    for (int i = 0; i < p.length; ++i) {
      if ((p[i] & 1) == 0) {
        return -1;
      }
      sum += p[i] / 2;
      for (int j = 0; j < i; ++j) {
        sum += (mLcm ? Functions.LCM : Functions.GCD).l(p[i], p[j]);
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z factorial = Functions.FACTORIAL.z(mN);
    final IntegerPartition ip = new IntegerPartition(mN);
    final int[] counts = new int[mN + 1];
    Z sum = Z.ZERO;
    int[] p;
    while ((p = ip.next()) != null) {
      final long e = exponent(p);
      if (e >= 0) {
        IntegerPartition.toCountForm(p, counts);
        sum = sum.add(factorial.divide(PartitionUtils.per(counts)).shiftLeft(e));
      }
    }
    return sum.divide(factorial);
  }
}
