package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192524 (A192523)/2.
 * @author Gregory Morse
 */
public class A192524 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192524() {
    super(new A192523(), Z::divide2);
  }
}
