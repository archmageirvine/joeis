package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192534 (A192533)/2.
 * @author Gregory Morse
 */
public class A192534 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192534() {
    super(new A192533(), Z::divide2);
  }
}
