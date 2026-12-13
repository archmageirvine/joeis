package irvine.oeis.a334;

import irvine.oeis.a068.A068914;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A334683 Antidiagonal sums of A068914.
 * @author Gregory Morse
 */
public class A334683 extends RowSumSequence {

  /** Construct the sequence. */
  public A334683() {
    super(0, new A068914());
  }
}
