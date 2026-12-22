package irvine.oeis.a402;

import irvine.oeis.MultiplicativeSequence;

/**
 * A402244 Largest divisor of n that is a term in A252895.
 * @author Gregory Morse
 */
public class A402244 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A402244() {
    super(1, (p, e) -> p.pow(4 * (e / 4) + Math.min(e % 4, 1)));
  }
}
