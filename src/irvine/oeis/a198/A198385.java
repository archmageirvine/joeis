package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A198385 Second of a triple of squares in arithmetic progression.
 * @author Gregory Morse
 */
public class A198385 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A198385() {
    super(1, new A198389(), Z::square);
  }
}
