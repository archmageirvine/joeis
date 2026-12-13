package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A357621 Half-alternating sum of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A357621 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A357621() {
    super(0, 0, p -> Z.valueOf(CompositionParts.signedSum(p, 3, false)));
  }
}
