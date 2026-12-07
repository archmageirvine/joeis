package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a002.A002620;

/**
 * A194061 Natural interspersion of A002620; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194061 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194061() {
    super(1, new A002620().skip(2), Mode.ARRAY);
  }
}
