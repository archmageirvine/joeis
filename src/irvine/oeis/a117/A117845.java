package irvine.oeis.a117;

import irvine.oeis.FiniteSequence;

/**
 * A117845 "hello, world" characters encoded in ASCII.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A117845 extends FiniteSequence {

  /** Construct the sequence. */
  public A117845() {
    super(0, FINITE, "hello, world".chars().toArray());
  }
}
