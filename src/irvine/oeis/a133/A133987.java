package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A133987 a(n) = A005704( (3^n + (-1)^n - 2)/4 ), where A005704(n) = number of partitions of 3n into powers of 3.
 * @author Gregory Morse
 */
public class A133987 extends RadixPartitions {

  /** Construct the sequence. */
  public A133987() {
    super(n -> 3, n -> Z.THREE.pow(n).subtract((n & 1) == 0 ? 1 : 3).divide(4).multiply(3));
  }
}
