package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196880 Number of partitions of n^2 into powers of 2.
 * @author Gregory Morse
 */
public class A196880 extends RadixPartitions {

  /** Construct the sequence. */
  public A196880() {
    super(n -> 2, n -> Z.valueOf(n).square());
  }
}
