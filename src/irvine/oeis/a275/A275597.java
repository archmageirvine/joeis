package irvine.oeis.a275;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A275597
 * @author Gregory Morse
 */
public class A275597 extends RowSumSequence {

  /** Construct the sequence. */
  public A275597() {
    super(1, new A275595());
  }
}
