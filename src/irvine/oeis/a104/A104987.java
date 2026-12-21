package irvine.oeis.a104;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A104987 Row sums of triangle A104986, which equals the matrix logarithm of triangle A104980.
 * @author Gregory Morse
 */
public class A104987 extends RowSumSequence {

  /** Construct the sequence. */
  public A104987() {
    super(0, new A104986());
  }
}
