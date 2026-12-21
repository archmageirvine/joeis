package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A124765 Number of monotonically decreasing runs for compositions in standard order.
 * @author Gregory Morse
 */
public class A124765 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124765() {
    super(0, 0, p -> Z.valueOf(CompositionParts.runLeaders(p, CompositionParts.RunType.NONINCREASING).length));
  }
}
