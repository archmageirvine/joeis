package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323514 a(n) = 1 if the greatest common divisor of the set of solutions to phi(x) = n is larger than one, otherwise 0.
 * @author Gregory Morse
 */
public class A323514 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A323514() {
    super(1, new A323169(), gcd -> gcd.compareTo(Z.ONE) > 0 ? Z.ONE : Z.ZERO);
  }
}
