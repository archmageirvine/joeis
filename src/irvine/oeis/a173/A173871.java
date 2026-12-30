package irvine.oeis.a173;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.Sequence0;

/**
 * A173871 Row sums of A114994.
 * @author Gregory Morse
 */
public class A173871 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return IntegerPartition.iterate(++mN, Z.ZERO, (sum, p) -> sum.add(CompositionParts.rank(p)));
  }
}
