package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194071 Natural interspersion of A194069; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194071 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194071() {
    super(1, new A194069(), Mode.ARRAY);
  }
}
