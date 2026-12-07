package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a000.A000290;

/**
 * A194032 Natural interspersion of the squares (1,4,9,16,25,...), a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194032 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194032() {
    super(1, new A000290().skip(1), Mode.ARRAY);
  }
}
