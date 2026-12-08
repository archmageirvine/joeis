package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194107 Natural fractal sequence of A194106.
 * @author Gregory Morse
 */
public class A194107 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194107() {
    super(1, new A194106(), Mode.FRACTAL);
  }
}
