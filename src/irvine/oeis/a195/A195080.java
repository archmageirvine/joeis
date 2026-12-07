package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a008.A008621;

/**
 * A195080 Interspersion fractally induced by A008621, a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A195080 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195080() {
    super(new A008621().skip(1), Mode.ARRAY);
  }
}
