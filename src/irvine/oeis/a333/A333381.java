package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;

/**
 * A333381 Number of maximal anti-runs of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A333381 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333381() {
    super(0, 0, p -> Z.valueOf(CompositionParts.runLeaders(p, RunType.UNEQUAL).length));
  }
}
