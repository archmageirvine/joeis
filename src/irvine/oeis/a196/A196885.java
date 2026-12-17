package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196885 Number of partitions of n^7 into powers of 7.
 * @author Gregory Morse
 */
public class A196885 extends RadixPartitions {

  /** Construct the sequence. */
  public A196885() {
    super(n -> 7, n -> Z.valueOf(n).pow(7));
  }
}
