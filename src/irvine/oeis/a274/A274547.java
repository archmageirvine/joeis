package irvine.oeis.a274;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A274547 Number of set partitions of [n] with alternating parity of elements.
 * @author Gregory Morse
 */
public class A274547 extends RowSumSequence {

  /** Construct the sequence. */
  public A274547() {
    super(0, new A274581());
  }
}
