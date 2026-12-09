package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A255067 Terms of A255066 halved.
 * @author Gregory Morse
 */
public class A255067 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A255067() {
    super(0, new A255066(), Z::divide2);
  }
}
