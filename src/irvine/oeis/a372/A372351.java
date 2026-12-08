package irvine.oeis.a372;

import irvine.oeis.a371.A371094;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A372351 Odd bisection of A371094.
 * @author Gregory Morse
 */
public class A372351 extends AffineSubsequence {

  /** Construct the sequence. */
  public A372351() {
    super(1, new A371094(), 2, -1);
  }
}
