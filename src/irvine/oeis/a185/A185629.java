package irvine.oeis.a185;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A185629 Column 0 of triangle A185628; also, equals row sums of triangle A185624.
 * @author Gregory Morse
 */
public class A185629 extends RowSumSequence {

  /** Construct the sequence. */
  public A185629() {
    super(0, new A185624());
  }
}
