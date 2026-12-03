package irvine.oeis.a134;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A134054 Row sums of triangle A134049.
 * @author Gregory Morse
 */
public class A134054 extends RowSumSequence {

  /** Construct the sequence. */
  public A134054() {
    super(new A134049());
  }
}
