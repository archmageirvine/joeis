package irvine.oeis.a109;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A109156 Row sums of triangle A109152.
 * @author Gregory Morse
 */
public class A109156 extends RowSumSequence {

  /** Construct the sequence. */
  public A109156() {
    super(new A109152());
  }
}
