package irvine.oeis.a120;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A120109 Row sums of number triangle A120108.
 * @author Gregory Morse
 */
public class A120109 extends RowSumSequence {

  /** Construct the sequence. */
  public A120109() {
    super(0, new A120108());
  }
}
