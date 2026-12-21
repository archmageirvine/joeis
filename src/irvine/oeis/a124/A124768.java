package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A124768 Number of strictly increasing runs for compositions in standard order.
 * @author Gregory Morse
 */
public class A124768 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124768() {
    super(0, 0, p -> Z.valueOf(CompositionParts.runLeaders(p, CompositionParts.RunType.INCREASING).length));
  }
}
