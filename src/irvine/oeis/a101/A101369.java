package irvine.oeis.a101;

import irvine.oeis.recur.MexSequence;

/**
 * A101369 a(2n-1) = the smallest positive integer not occurring earlier in the sequence. a(2n) = the a(2n-1)th smallest positive integer among those not occurring earlier in the sequence.
 * @author Gregory Morse
 */
public class A101369 extends MexSequence {

  /** Construct the sequence. */
  public A101369() {
    super(1, (s, n) -> (n & 1) == 1 ? s.mex() : s.previous().add(n - 1), "");
  }
}
