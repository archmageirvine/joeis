package irvine.oeis.a321;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A321399 Antidiagonal sums of A321400.
 * @author Gregory Morse
 */
public class A321399 extends RowSumSequence {

  /** Construct the sequence. */
  public A321399() {
    super(0, new A321400());
  }
}
