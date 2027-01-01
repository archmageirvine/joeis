package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a304.A304796;

/**
 * A301854 Number of positive special sums of integer partitions of n.
 * @author Gregory Morse
 */
public class A301854 extends Sequence1 {

  private final Sequence mA = new A304796().skip(1);
  private int mN = 0;

  @Override
  public Z next() {
    return mA.next().subtract(Functions.PARTITIONS.z(++mN));
  }
}
