package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A111836 Number of partitions of 7*8^n into powers of 8, also equals column 1 of triangle A111835, which shifts columns left and up under matrix 8th power.
 * @author Gregory Morse
 */
public class A111836 extends RadixPartitions {

  /** Construct the sequence. */
  public A111836() {
    super(n -> 8, n -> Z.valueOf(8).pow(n).multiply(7));
  }
}
