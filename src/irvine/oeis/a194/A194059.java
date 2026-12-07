package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a001.A001911;

/**
 * A194059 Natural interspersion of A001911 (Fibonacci numbers minus 2); a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194059 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194059() {
    super(1, new A001911().skip(1), Mode.ARRAY);
  }
}
