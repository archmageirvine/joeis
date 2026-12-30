package irvine.oeis.a274;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A274184 Length of row n of the array in A274183.
 * @author Gregory Morse
 */
public class A274184 extends RowSumSequence {

  /** Construct the sequence. */
  public A274184() {
    super(0, new A274190());
  }
}
