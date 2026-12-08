package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194074 Natural fractal sequence of A194073.
 * @author Gregory Morse
 */
public class A194074 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194074() {
    super(1, new A194073(), Mode.FRACTAL);
  }
}
