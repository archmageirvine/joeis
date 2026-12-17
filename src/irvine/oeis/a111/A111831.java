package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A111831 Number of partitions of 6*7^n into powers of 7, also equals column 1 of triangle A111830, which shifts columns left and up under matrix 7th power.
 * @author Gregory Morse
 */
public class A111831 extends RadixPartitions {

  /** Construct the sequence. */
  public A111831() {
    super(n -> 7, n -> Z.valueOf(7).pow(n).multiply(6));
  }
}
