package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A124766 Number of monotonically increasing runs for compositions in standard order.
 * @author Gregory Morse
 */
public class A124766 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124766() {
    super(0, 0, p -> Z.valueOf(CompositionParts.runLeaders(p, CompositionParts.RunType.NONDECREASING).length));
  }
}
