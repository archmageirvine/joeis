package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A238132 Number of parts in all partitions of n into even number of distinct parts.
 * @author Gregory Morse
 */
public class A238132 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A238132() {
    super(0, true, 1, k -> (k & 1) == 0 ? Z.valueOf(k) : Z.ZERO);
  }
}
