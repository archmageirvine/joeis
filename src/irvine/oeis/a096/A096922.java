package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A096922 Numbers m for which there is a unique k such that m = k + (product of nonzero digits of k).
 * @author Gregory Morse
 */
public class A096922 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096922() {
    super(1, 1, new A096972(), Z.valueOf(1));
  }
}
