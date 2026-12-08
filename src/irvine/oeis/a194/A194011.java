package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a002.A002061;

/**
 * A194011 Natural interspersion of A002061; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194011 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194011() {
    super(1, new A002061().skip(1), Mode.ARRAY);
  }
}
