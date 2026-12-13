package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A353854 Length of the trajectory of the composition run-sum transformation (condensation) of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A353854 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A353854() {
    super(0, 0, p -> Z.valueOf(CompositionParts.trajectoryLength(p)));
  }
}
