package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196889 Number of partitions of 2^n into powers of n.
 * @author Gregory Morse
 */
public class A196889 extends RadixPartitions {

  /** Construct the sequence. */
  public A196889() {
    super(n -> n, n -> Z.valueOf(2).pow(n));
  }
}
