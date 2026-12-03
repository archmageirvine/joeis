package irvine.oeis.a105;

import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.a087.A087256;

/**
 * A105730 Number of different initial values for 3x+1 trajectories in which the largest term appearing in the iteration is 2^(6n+4).
 * @author Gregory Morse
 */
public class A105730 extends AffineSubsequence {

  /** Construct the sequence. */
  public A105730() {
    super(0, new A087256(), 6, 4);
  }
}
