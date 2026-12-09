package irvine.oeis.a220;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A220498 Number of E-toothpicks (or tridents) added at n-th stage to the structure of the equilateral triangle of A220478.
 * A220478.
 * @author Gregory Morse
 */
public class A220498 extends DifferenceSequence {

  /** Construct the sequence. */
  public A220498() {
    super(0, new PrependSequence(new A220478(), 0));
  }
}
