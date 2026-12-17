package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196888 Number of partitions of n^10 into powers of 10.
 * @author Gregory Morse
 */
public class A196888 extends RadixPartitions {

  /** Construct the sequence. */
  public A196888() {
    super(n -> 10, n -> Z.valueOf(n).pow(10));
  }
}
