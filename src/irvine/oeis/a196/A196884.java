package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196884 Number of partitions of n^6 into powers of 6.
 * @author Gregory Morse
 */
public class A196884 extends RadixPartitions {

  /** Construct the sequence. */
  public A196884() {
    super(n -> 6, n -> Z.valueOf(n).pow(6));
  }
}
