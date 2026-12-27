package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.a078.A078841;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A101695 a(n) = n-th n-almost prime.
 * @author Gregory Morse
 */
public class A101695 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A101695() {
    super(1, new A078841(), Z::multiply2);
  }
}
