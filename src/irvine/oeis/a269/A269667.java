package irvine.oeis.a269;

import irvine.oeis.a270.A270172;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A269667 a(n) = A270172(10*n).
 * @author Gregory Morse
 */
public class A269667 extends AffineSubsequence {

  /** Construct the sequence. */
  public A269667() {
    super(0, new A270172(), 10, 0);
  }
}
