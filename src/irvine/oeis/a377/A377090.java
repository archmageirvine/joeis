package irvine.oeis.a377;

import irvine.oeis.AbsoluteGreedySequence;

/**
 * A377090 a(0) = 0; thereafter, for n &gt; 0, a(n) is the least integer (in absolute value) not yet in the sequence such that the absolute difference between a(n-1) and a(n) is a prime number; in case of a tie, preference is given to the positive value.
 * @author Gregory Morse
 */
public class A377090 extends AbsoluteGreedySequence {

  /** Construct the sequence. */
  public A377090() {
    super(0, (u, v) -> u.subtract(v).abs().isProbablePrime(), 0);
  }
}
