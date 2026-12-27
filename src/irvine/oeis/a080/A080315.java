package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080315 a(n) = A080313(n)/2.
 * @author Gregory Morse
 */
public class A080315 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080315() {
    super(0, new A080313(), Z::divide2);
  }
}
