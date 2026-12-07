package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a028.A028387;

/**
 * A194034 Natural interspersion of A028387, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194034 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194034() {
    super(1, new A028387(), Mode.ARRAY);
  }
}
