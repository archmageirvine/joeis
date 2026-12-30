package irvine.oeis.a274;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A274194
 * @author Gregory Morse
 */
public class A274194 extends RowSumSequence {

  /** Construct the sequence. */
  public A274194() {
    super(0, new A274193());
  }
}
