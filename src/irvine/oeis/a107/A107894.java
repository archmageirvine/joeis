package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.gf.WeightedPartitionFactors;

/**
 * A107894 Sum over the products of factorials of parts in all partitions of n where the sum runs over the number of different parts only.
 * @author Gregory Morse
 */
public class A107894 extends WeightedPartitionFactors {

  /** Construct the sequence. */
  public A107894() {
    super(false, (k, r) -> Functions.FACTORIAL.z(k));
  }
}
