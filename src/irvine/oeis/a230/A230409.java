package irvine.oeis.a230;

import irvine.oeis.PartialSumSequence;

/**
 * A230409 Partial sums of A230407.
 * @author Gregory Morse
 */
public class A230409 extends PartialSumSequence {

  /** Construct the sequence. */
  public A230409() {
    super(0, new A230407());
  }
}
