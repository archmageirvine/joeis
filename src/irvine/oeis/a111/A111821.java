package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A111821 Number of partitions of 4*5^n into powers of 5, also equals column 1 of triangle A111820, which shifts columns left and up under matrix 5th power.
 * @author Gregory Morse
 */
public class A111821 extends RadixPartitions {

  /** Construct the sequence. */
  public A111821() {
    super(n -> 5, n -> Z.valueOf(5).pow(n).multiply(4));
  }
}
