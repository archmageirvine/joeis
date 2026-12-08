package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a034.A034856;

/**
 * A194038 Natural interspersion of A034856, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194038 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194038() {
    super(0, new A034856(), Mode.ARRAY);
  }
}
