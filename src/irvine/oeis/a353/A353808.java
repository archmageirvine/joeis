package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A353808 a(n) = 1 if A187730(n) &lt; A049559(n), otherwise 0. Here A187730(n) and A049559(n) are the greatest common divisors between Carmichael lambda(n) and n-1, and between Euler phi(n) and n-1, respectively.
 * @author Gregory Morse
 */
public class A353808 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A353808() {
    super(new A353801(), n -> n.isOne() ? Z.ZERO : Z.ONE);
  }
}
