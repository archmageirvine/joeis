package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A357623 Skew-alternating sum of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A357623 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A357623() {
    super(0, 0, p -> Z.valueOf(CompositionParts.signedSum(p, 9, false)));
  }
}
