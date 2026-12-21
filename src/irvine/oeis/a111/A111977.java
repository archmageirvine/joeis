package irvine.oeis.a111;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A111977 Row sums of triangle A111975, which shifts columns left and up under matrix square.
 * @author Gregory Morse
 */
public class A111977 extends RowSumSequence {

  /** Construct the sequence. */
  public A111977() {
    super(0, new A111975());
  }
}
