package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A096925 Numbers n for which there are exactly four k such that n = k + (product of nonzero digits of k).
 * @author Gregory Morse
 */
public class A096925 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096925() {
    super(1, 1, new A096972(), Z.valueOf(4));
  }
}
