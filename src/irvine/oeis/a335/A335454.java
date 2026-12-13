package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionPatternCounts;

/**
 * A335454 Number of normal patterns matched by the n-th composition in standard order (A066099).
 * @author Gregory Morse
 */
public class A335454 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A335454() {
    super(0, 0, p -> Z.valueOf(CompositionPatternCounts.matched(p, false)));
  }
}
