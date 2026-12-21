package irvine.oeis.a098;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A098540 Row sums of triangle A098539, which shifts left one column under the matrix square.
 * @author Gregory Morse
 */
public class A098540 extends RowSumSequence {

  /** Construct the sequence. */
  public A098540() {
    super(0, new A098539());
  }
}
