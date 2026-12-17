package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196887 Number of partitions of n^9 into powers of 9.
 * @author Gregory Morse
 */
public class A196887 extends RadixPartitions {

  /** Construct the sequence. */
  public A196887() {
    super(n -> 9, n -> Z.valueOf(n).pow(9));
  }
}
