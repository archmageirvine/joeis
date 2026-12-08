package irvine.oeis.a160;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;

/**
 * A160124 Total number of squares and rectangles after n stages in the toothpick structure of A139250.
 * @author Gregory Morse
 */
public class A160124 extends PartialSumSequence {

  /** Construct the sequence. */
  public A160124() {
    super(0, new PrependSequence(new A160125(), 0));
  }
}
