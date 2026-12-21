package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A124767 Number of level runs for compositions in standard order.
 * @author Gregory Morse
 */
public class A124767 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124767() {
    super(0, 0, p -> Z.valueOf(CompositionParts.runLeaders(p, CompositionParts.RunType.EQUAL).length));
  }
}
