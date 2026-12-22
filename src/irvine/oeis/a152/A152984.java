package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A152984 Absolute values of A152864.
 * @author Gregory Morse
 */
public class A152984 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A152984() {
    super(1, new A152864(), Z::abs);
  }
}
