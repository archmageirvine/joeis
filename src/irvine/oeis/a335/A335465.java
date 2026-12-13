package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionPatternCounts;

/**
 * A335465 Number of minimal normal patterns avoided by the n-th composition in standard order (A066099).
 * @author Gregory Morse
 */
public class A335465 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A335465() {
    super(0, 0, p -> Z.valueOf(CompositionPatternCounts.basis(p)));
  }
}
