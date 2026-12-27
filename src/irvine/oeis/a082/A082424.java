package irvine.oeis.a082;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A082424 Coefficient of s(2n) in s(n,n) * s(n,n) * s(n,n) * s(n,n) * s(n,n) * s(n,n), where s(n,n) is the Schur function indexed by two parts of size n, s(2n) is the Schur function corresponding to the trivial representation and * represents the inner or Kronecker product.
 * @author Gregory Morse
 */
public class A082424 extends Sequence0 {

  private final int mPower;
  private int mN = -1;

  protected A082424(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A082424() {
    this(6);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // By Jacobi-Trudi the character is the difference of the numbers of
    // fixed n- and (n-1)-subsets. Such subsets are unions of whole cycles.
    final Z[] counts = new Z[mN + 1];
    final IntegerPartition part = new IntegerPartition(2 * mN, mN + 1);
    Z sum = Z.ZERO;
    int[] p;
    while ((p = part.next()) != null) {
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (final int cycle : p) {
        for (int j = mN; j >= cycle; --j) {
          counts[j] = counts[j].add(counts[j - cycle]);
        }
      }
      final Z chi = counts[mN].subtract(counts[mN - 1]);
      if (!chi.isZero()) {
        sum = sum.add(IntegerPartition.permCount(p).multiply(chi.pow(mPower)));
      }
    }
    return sum.divide(Functions.FACTORIAL.z(2 * mN));
  }
}
