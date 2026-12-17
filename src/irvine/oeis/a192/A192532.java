package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192532 (A192531)/2.
 * @author Gregory Morse
 */
public class A192532 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192532() {
    super(new A192531(), Z::divide2);
  }
}
