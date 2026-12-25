package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A238131 Number of parts in all partitions of n into odd number of distinct parts.
 * @author Gregory Morse
 */
public class A238131 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A238131() {
    super(0, true, 1, k -> (k & 1) == 1 ? Z.valueOf(k) : Z.ZERO);
  }
}
