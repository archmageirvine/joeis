package irvine.oeis.a266;

import java.util.NavigableMap;

import irvine.math.z.Z;
import irvine.oeis.PartitionMultiplicityProducts;
import irvine.oeis.Sequence0;

/**
 * A266477 Triangle read by rows in which T(n,k) is the number of partitions of n with product of multiplicities of parts equal to k; n&gt;=0, 1&lt;=k&lt;=A266480(n).
 * parts equal to k; n&gt;=0, 1&lt;=k&lt;=A266480(n).
 * @author Gregory Morse
 */
public class A266477 extends Sequence0 {

  /** Construct the sequence. */
  public A266477() {
    super();
  }

  private int mN = -1;
  private Z mK = Z.ONE;
  private NavigableMap<Z, Z> mRow;

  @Override
  public Z next() {
    if (mRow == null || mK.compareTo(mRow.lastKey()) > 0) {
      mRow = PartitionMultiplicityProducts.distribution(++mN);
      mK = Z.ONE;
    }
    final Z result = mRow.getOrDefault(mK, Z.ZERO);
    mK = mK.add(1);
    return result;
  }
}
