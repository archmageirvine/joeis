package irvine.oeis.a260;

import irvine.oeis.a258.A258409;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A260300 Bisection of A258409: a(n) = A258409(2n+1).
 * @author Gregory Morse
 */
public class A260300 extends AffineSubsequence {

  /** Construct the sequence. */
  public A260300() {
    super(1, new A258409(), 2, 1);
  }
}
