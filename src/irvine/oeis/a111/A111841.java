package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A111841 Number of partitions of 3^n-1 into powers of 3, also equals column 0 of triangle A111840, which shifts columns left and up under matrix cube.
 * @author Gregory Morse
 */
public class A111841 extends RadixPartitions {

  /** Construct the sequence. */
  public A111841() {
    super(n -> 3, n -> Z.valueOf(3).pow(n).subtract(1));
  }
}
