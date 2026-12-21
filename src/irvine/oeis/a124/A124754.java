package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A124754 Alternating sum of compositions in standard order.
 * @author Gregory Morse
 */
public class A124754 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124754() {
    super(0, 0, p -> Z.valueOf(CompositionParts.signedSum(p, 5, false)));
  }
}
