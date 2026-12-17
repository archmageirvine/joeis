package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A196890 Number of partitions of 3^n into powers of n.
 * @author Gregory Morse
 */
public class A196890 extends RadixPartitions {

  /** Construct the sequence. */
  public A196890() {
    super(n -> n, n -> Z.valueOf(3).pow(n));
  }
}
