package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a087.A087483;

/**
 * A194067 Natural interspersion of A087483; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194067 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194067() {
    super(1, new A087483(), Mode.ARRAY);
  }
}
