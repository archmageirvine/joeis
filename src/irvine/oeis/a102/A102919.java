package irvine.oeis.a102;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A102919 Row sums of triangle A102916.
 * @author Gregory Morse
 */
public class A102919 extends RowSumSequence {

  /** Construct the sequence. */
  public A102919() {
    super(0, new A102916());
  }
}
