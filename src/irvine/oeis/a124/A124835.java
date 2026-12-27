package irvine.oeis.a124;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A124835 Row sums of triangle A124834.
 * @author Gregory Morse
 */
public class A124835 extends RowSumSequence {

  /** Construct the sequence. */
  public A124835() {
    super(0, new A124834());
  }
}
