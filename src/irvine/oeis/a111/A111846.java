package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A111846 Number of partitions of 4^n - 1 into powers of 4, also equals column 0 of triangle A111845, which shifts columns left and up under matrix 4th power.
 * @author Gregory Morse
 */
public class A111846 extends RadixPartitions {

  /** Construct the sequence. */
  public A111846() {
    super(n -> 4, n -> Z.valueOf(4).pow(n).subtract(1));
  }
}
