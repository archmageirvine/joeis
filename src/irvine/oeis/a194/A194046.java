package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a052.A052905;

/**
 * A194046 Natural interspersion of A052905, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194046 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194046() {
    super(1, new A052905(), Mode.ARRAY);
  }
}
