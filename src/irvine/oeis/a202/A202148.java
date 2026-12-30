package irvine.oeis.a202;

import irvine.oeis.a080.A080381;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A202148 Sum of rows of the triangle in A080381.
 * @author Gregory Morse
 */
public class A202148 extends RowSumSequence {

  /** Construct the sequence. */
  public A202148() {
    super(0, new A080381());
  }
}
