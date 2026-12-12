package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a103.A103230;

/**
 * A332570 Numbers that are norm-abundant in Gaussian integers.
 * @author Gregory Morse
 */
public class A332570 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A332570() {
    super(1, 1, new A103230(), (k, v) -> v.compareTo(Z.valueOf(k).square().multiply2()) > 0);
  }
}
