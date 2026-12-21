package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a014.A014739;

/**
 * A194051 Natural interspersion of A194050, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194051 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194051() {
    super(1, new A014739(), Mode.ARRAY);
  }
}
