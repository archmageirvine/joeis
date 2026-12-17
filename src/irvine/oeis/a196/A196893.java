package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196893 Number of partitions of 6^n into powers of n.
 * @author Gregory Morse
 */
public class A196893 extends RadixPartitions {

  /** Construct the sequence. */
  public A196893() {
    super(n -> n, n -> Z.valueOf(6).pow(n));
  }
}
