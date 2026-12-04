package irvine.oeis.a349;

import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.a347.A347233;

/**
 * A349339 Odd bisection of the M\u00f6bius transform of A126760.
 * @author Gregory Morse
 */
public class A349339 extends AffineSubsequence {

  /** Construct the sequence. */
  public A349339() {
    super(1, new A347233(), 2, -1);
  }
}
