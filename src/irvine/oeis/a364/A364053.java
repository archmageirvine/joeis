package irvine.oeis.a364;

import irvine.factor.util.DivisorSubsetSums;
import irvine.math.z.Z;
import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.FilterNumberSequence;

/**
 * A364053 Zumkeller numbers whose divisors can be partitioned into two disjoint sets with equal products.
 * @author Gregory Morse
 */
public class A364053 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A364053() {
    super(1, n -> DivisorSubsetSums.deficiency(Z.valueOf(n)).isZero() && DivisorSetPartitions.equalProducts(n, false));
  }
}
