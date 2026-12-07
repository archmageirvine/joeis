package irvine.oeis.a253;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a098.A098550;

/**
 * A253768 Partial sums of A098550.
 * @author Gregory Morse
 */
public class A253768 extends PartialSumSequence {

  /** Construct the sequence. */
  public A253768() {
    super(1, new A098550());
  }
}
