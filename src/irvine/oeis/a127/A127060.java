package irvine.oeis.a127;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A127060 Row sums of triangle A127058.
 * @author Gregory Morse
 */
public class A127060 extends RowSumSequence {

  /** Construct the sequence. */
  public A127060() {
    super(0, new A127058());
  }
}
