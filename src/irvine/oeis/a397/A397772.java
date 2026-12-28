package irvine.oeis.a397;

import irvine.math.z.Z;
import irvine.oeis.a351.A351830;
import irvine.oeis.transform.InverseMobiusTransformSequence;

/**
 * A397772 Inverse M\u00f6bius transform of A351830.
 * @author Gregory Morse
 */
public class A397772 extends InverseMobiusTransformSequence {

  /** Construct the sequence. */
  public A397772() {
    super(1, new A351830(), 1, Z.ZERO);
    next();
  }
}
