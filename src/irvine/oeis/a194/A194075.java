package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194075 Natural interspersion of A194073; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194075 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194075() {
    super(1, new A194073(), Mode.ARRAY);
  }
}
