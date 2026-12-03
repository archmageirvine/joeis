package irvine.oeis.a109;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A109286 Row sums of triangle A109282.
 * @author Gregory Morse
 */
public class A109286 extends RowSumSequence {

  /** Construct the sequence. */
  public A109286() {
    super(new A109282());
  }
}
