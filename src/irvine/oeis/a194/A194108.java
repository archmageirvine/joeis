package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194108 Natural interspersion of A194106; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194108 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194108() {
    super(1, new A194106(), Mode.ARRAY);
  }
}
