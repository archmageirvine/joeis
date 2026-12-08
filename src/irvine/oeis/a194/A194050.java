package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a014.A014739;

/**
 * A194050 Natural fractal sequence of A014739.
 * @author Gregory Morse
 */
public class A194050 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194050() {
    super(1, new A014739(), Mode.FRACTAL);
  }
}
