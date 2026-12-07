package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194104 Natural interspersion of A194102; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194104 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194104() {
    super(1, new A194102(), Mode.ARRAY);
  }
}
