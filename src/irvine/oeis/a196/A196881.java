package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196881 Number of partitions of n^3 into powers of 3.
 * @author Gregory Morse
 */
public class A196881 extends RadixPartitions {

  /** Construct the sequence. */
  public A196881() {
    super(n -> 3, n -> Z.valueOf(n).pow(3));
  }
}
