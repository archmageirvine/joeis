package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionPatternCounts;

/**
 * A335474 Number of nonempty normal patterns contiguously matched by the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A335474 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A335474() {
    super(0, 0, p -> Z.valueOf(CompositionPatternCounts.matched(p, true) - 1));
  }
}
