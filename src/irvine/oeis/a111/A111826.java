package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A111826 Number of partitions of 5*6^n into powers of 6, also equals column 1 of triangle A111825, which shifts columns left and up under matrix 6th power.
 * @author Gregory Morse
 */
public class A111826 extends RadixPartitions {

  /** Construct the sequence. */
  public A111826() {
    super(n -> 6, n -> Z.valueOf(6).pow(n).multiply(5));
  }
}
