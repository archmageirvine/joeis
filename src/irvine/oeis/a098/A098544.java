package irvine.oeis.a098;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A098544 Row sums of triangle A098542, which shifts left and up under the matrix square.
 * @author Gregory Morse
 */
public class A098544 extends RowSumSequence {

  /** Construct the sequence. */
  public A098544() {
    super(0, new A098542());
  }
}
