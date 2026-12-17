package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A111817 Number of partitions of 3*4^n into powers of 4, also equals column 1 of triangle A078536, which shifts columns left and up under matrix 4th power.
 * @author Gregory Morse
 */
public class A111817 extends RadixPartitions {

  /** Construct the sequence. */
  public A111817() {
    super(n -> 4, n -> Z.valueOf(4).pow(n).multiply(3));
  }
}
