package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a060.A060432;

/**
 * A194077 Natural interspersion of A060432; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194077 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194077() {
    super(1, new A060432(), Mode.ARRAY);
  }
}
