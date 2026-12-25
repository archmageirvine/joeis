package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A278297 a(n) = A278296(n) - A238132(n).
 * @author Gregory Morse
 */
public class A278297 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A278297() {
    super(0, true, 1, k -> (k & 1) == 0 ? Z.ONE.shiftLeft(k / 2).subtract(k) : Z.ZERO);
  }
}
