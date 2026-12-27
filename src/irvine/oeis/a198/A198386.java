package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A198386 Third of a triple of squares in arithmetic progression.
 * @author Gregory Morse
 */
public class A198386 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A198386() {
    super(1, new A198390(), Z::square);
  }
}
