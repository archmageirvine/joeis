package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196882 Number of partitions of n^4 into powers of 4.
 * @author Gregory Morse
 */
public class A196882 extends RadixPartitions {

  /** Construct the sequence. */
  public A196882() {
    super(n -> 4, n -> Z.valueOf(n).pow(4));
  }
}
