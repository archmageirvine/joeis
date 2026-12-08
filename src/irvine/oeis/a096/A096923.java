package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A096923 Numbers m for which there are exactly two k such that m = k + (product of nonzero digits of k).
 * @author Gregory Morse
 */
public class A096923 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096923() {
    super(1, 1, new A096972(), Z.valueOf(2));
  }
}
