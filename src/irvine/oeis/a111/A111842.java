package irvine.oeis.a111;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A111842 Row sums of triangle A111840, which shifts columns left and up under matrix cube.
 * @author Gregory Morse
 */
public class A111842 extends RowSumSequence {

  /** Construct the sequence. */
  public A111842() {
    super(0, new A111840());
  }
}
