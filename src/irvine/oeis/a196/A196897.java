package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196897 Number of partitions of 10^n into powers of n.
 * @author Gregory Morse
 */
public class A196897 extends RadixPartitions {

  /** Construct the sequence. */
  public A196897() {
    super(n -> n, n -> Z.valueOf(10).pow(n));
  }
}
