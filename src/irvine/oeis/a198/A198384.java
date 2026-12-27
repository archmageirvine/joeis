package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A198384 First of a triple of squares in arithmetic progression.
 * @author Gregory Morse
 */
public class A198384 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A198384() {
    super(1, new A198388(), Z::square);
  }
}
