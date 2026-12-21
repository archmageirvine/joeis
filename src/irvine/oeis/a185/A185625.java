package irvine.oeis.a185;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A185625 Column 0 of triangle A185624; also, equals row sums of triangle A185620.
 * @author Gregory Morse
 */
public class A185625 extends RowSumSequence {

  /** Construct the sequence. */
  public A185625() {
    super(0, new A185620());
  }
}
