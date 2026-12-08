package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a000.A000071;

/**
 * A194055 Natural fractal sequence of A000071 (Fibonacci numbers minus 1).
 * @author Gregory Morse
 */
public class A194055 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194055() {
    super(1, new A000071().skip(2), Mode.FRACTAL);
  }
}
