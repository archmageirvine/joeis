package irvine.oeis.a185;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A185631 Row sums of triangle A185628.
 * @author Gregory Morse
 */
public class A185631 extends RowSumSequence {

  /** Construct the sequence. */
  public A185631() {
    super(0, new A185628());
  }
}
