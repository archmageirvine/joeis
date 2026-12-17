package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196886 Number of partitions of n^8 into powers of 8.
 * @author Gregory Morse
 */
public class A196886 extends RadixPartitions {

  /** Construct the sequence. */
  public A196886() {
    super(n -> 8, n -> Z.valueOf(n).pow(8));
  }
}
