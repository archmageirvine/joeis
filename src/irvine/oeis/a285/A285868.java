package irvine.oeis.a285;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A285868 Row sums of triangle A285867.
 * @author Gregory Morse
 */
public class A285868 extends RowSumSequence {

  /** Construct the sequence. */
  public A285868() {
    super(0, new A285867());
  }
}
