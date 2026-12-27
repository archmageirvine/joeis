package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A352313 a(n) is -2^(2n) times the derivative of order 2n of the logarithm of J_0(x) (the Bessel function of the first kind of order zero) evaluated at zero.
 * @author Gregory Morse
 */
public class A352313 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A352313() {
    super(new A352284(), Z::abs);
  }
}
