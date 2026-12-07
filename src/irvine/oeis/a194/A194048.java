package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a000.A000330;

/**
 * A194048 Natural interspersion of A000330, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194048 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194048() {
    super(1, new A000330().skip(1), Mode.ARRAY);
  }
}
