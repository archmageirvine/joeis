package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a028.A028872;

/**
 * A194036 Natural interspersion of A028872, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194036 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194036() {
    super(1, new A028872(), Mode.ARRAY);
  }
}
