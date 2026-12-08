package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a054.A054347;

/**
 * A194053 Natural fractal sequence of A054347.
 * @author Gregory Morse
 */
public class A194053 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194053() {
    super(1, new A054347().skip(1), Mode.FRACTAL);
  }
}
