package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194100 Natural interspersion of A194126; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194100 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194100() {
    super(1, new A194126(), Mode.ARRAY);
  }
}
