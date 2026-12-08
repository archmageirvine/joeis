package irvine.oeis.a251;

import irvine.oeis.a098.A098548;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A251535 Bisection A098548(2n+1).
 * @author Gregory Morse
 */
public class A251535 extends AffineSubsequence {

  /** Construct the sequence. */
  public A251535() {
    super(0, new A098548(), 2, 1);
  }
}
