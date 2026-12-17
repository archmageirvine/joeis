package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196896 Number of partitions of 9^n into powers of n.
 * @author Gregory Morse
 */
public class A196896 extends RadixPartitions {

  /** Construct the sequence. */
  public A196896() {
    super(n -> n, n -> Z.valueOf(9).pow(n));
  }
}
