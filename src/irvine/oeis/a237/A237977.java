package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A237977 Number of strict partitions of n such that (least part) &lt;= number of parts.
 * @author Gregory Morse
 */
public class A237977 extends Sequence0 {

  private final A237979 mSeq = new A237979();
  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ZERO : Functions.DISTINCT_PARTITIONS.z(mN).subtract(mSeq.next());
  }
}
