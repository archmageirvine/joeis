package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196894 Number of partitions of 7^n into powers of n.
 * @author Gregory Morse
 */
public class A196894 extends RadixPartitions {

  /** Construct the sequence. */
  public A196894() {
    super(n -> n, n -> Z.valueOf(7).pow(n));
  }
}
