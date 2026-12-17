package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A179052 Range and record values of number of partitions of n into powers of 10 (cf. A179051).
 * @author Gregory Morse
 */
public class A179052 extends RadixPartitions {

  /** Construct the sequence. */
  public A179052() {
    super(n -> 10, n -> Z.valueOf(10L * n));
  }
}
