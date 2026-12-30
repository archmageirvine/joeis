package irvine.oeis.a402;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A402030 Row sums of the triangle A402029.
 * @author Gregory Morse
 */
public class A402030 extends RowSumSequence {

  /** Construct the sequence. */
  public A402030() {
    super(0, new A402029());
  }
}
