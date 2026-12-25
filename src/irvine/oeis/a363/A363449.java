package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A363449 Number of noncrossing partitions of the n-set with some pair of singletons {i} and {j} that can be merged into {i,j} and leave the partition a noncrossing-partition.
 * @author Gregory Morse
 */
public class A363449 extends A363448 {

  private int mN = -1;

  @Override
  public Z next() {
    return Functions.CATALAN.z(++mN).subtract(super.next());
  }
}
