package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A262412 A262411 in ternary representation.
 * @author Gregory Morse
 */
public class A262412 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A262412() {
    super(1, new A262411(), v -> new Z(v.toString(3)));
  }
}
