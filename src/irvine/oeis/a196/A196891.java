package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196891 Number of partitions of 4^n into powers of n.
 * @author Gregory Morse
 */
public class A196891 extends RadixPartitions {

  /** Construct the sequence. */
  public A196891() {
    super(n -> n, n -> Z.valueOf(4).pow(n));
  }
}
