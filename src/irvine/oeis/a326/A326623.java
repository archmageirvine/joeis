package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A326623 Heinz numbers of integer partitions whose geometric mean is an integer.
 * @author Gregory Morse
 */
public class A326623 extends HeinzPartitionSequence {

  static boolean integralMean(final int[] p) {
    final Z prod = Z.valueOf(product(p));
    return prod.root(p.length).pow(p.length).equals(prod);
  }

  /** Construct the sequence. */
  public A326623() {
    super(false, p -> integralMean(p));
  }
}
