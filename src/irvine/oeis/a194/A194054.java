package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a054.A054347;

/**
 * A194054 Natural interspersion of A054347; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194054 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194054() {
    super(1, new A054347().skip(1), Mode.ARRAY);
  }
}
