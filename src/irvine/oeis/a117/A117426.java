package irvine.oeis.a117;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A117426 Row sums of triangle A117425.
 * @author Gregory Morse
 */
public class A117426 extends RowSumSequence {

  /** Construct the sequence. */
  public A117426() {
    super(new A117425());
  }
}
