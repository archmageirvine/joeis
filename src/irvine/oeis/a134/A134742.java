package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A134742 Numbers whose square is a permutational number A134640.
 * @author Gregory Morse
 */
public class A134742 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A134742() {
    super(1, new A134741(), Z::sqrt);
  }
}
