package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196895 Number of partitions of 8^n into powers of n.
 * @author Gregory Morse
 */
public class A196895 extends RadixPartitions {

  /** Construct the sequence. */
  public A196895() {
    super(n -> n, n -> Z.valueOf(8).pow(n));
  }
}
