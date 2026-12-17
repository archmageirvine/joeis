package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192538 (A192537)/2.
 * @author Gregory Morse
 */
public class A192538 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192538() {
    super(new A192537(), Z::divide2);
  }
}
