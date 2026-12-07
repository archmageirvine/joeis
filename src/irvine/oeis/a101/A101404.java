package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A101404 a(n) = n*A101403(n).
 * @author Gregory Morse
 */
public class A101404 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A101404() {
    super(0, new A101403(), (n, v) -> Z.valueOf(n).multiply(v));
  }
}
