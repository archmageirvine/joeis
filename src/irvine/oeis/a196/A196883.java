package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196883 Number of partitions of n^5 into powers of 5.
 * @author Gregory Morse
 */
public class A196883 extends RadixPartitions {

  /** Construct the sequence. */
  public A196883() {
    super(n -> 5, n -> Z.valueOf(n).pow(5));
  }
}
