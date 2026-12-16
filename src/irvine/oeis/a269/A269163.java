package irvine.oeis.a269;

import irvine.oeis.ComplementSequence;

/**
 * A269163 Numbers which have a finite predecessor in Wolfram's Rule 30 cellular automaton; range of A269160 sorted into ascending order.
 * @author Gregory Morse
 */
public class A269163 extends ComplementSequence {

  /** Construct the sequence. */
  public A269163() {
    super(0, new A269164());
  }
}
