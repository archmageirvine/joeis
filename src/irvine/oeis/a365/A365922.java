package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A365922 Number of non-subset-sums of strict integer partitions of n.
 * @author Gregory Morse
 */
public class A365922 extends Sequence1 {

  private final Sequence mA = new A365925().skip(1);
  private int mN = 0;

  @Override
  public Z next() {
    return Functions.DISTINCT_PARTITIONS.z(++mN).multiply(mN + 1).subtract(mA.next());
  }
}
