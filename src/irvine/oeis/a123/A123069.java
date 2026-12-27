package irvine.oeis.a123;

import irvine.oeis.a047.A047701;

/**
 * A123069 Odd positive integers that are not the sum of four positive squares.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A123069 extends A047701 {

  /** Construct the sequence. */
  public A123069() {
    super(4, false, true, 41); // Conway, The Sensual (Quadratic) Form, p. 140.
  }
}
