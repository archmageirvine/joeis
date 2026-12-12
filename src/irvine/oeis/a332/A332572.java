package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a103.A103230;

/**
 * A332572 Numbers that are norm-deficient in Gaussian integers.
 * @author Gregory Morse
 */
public class A332572 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A332572() {
    super(1, 1, new A103230(), (k, v) -> v.compareTo(Z.valueOf(k).square().multiply2()) < 0);
  }
}
