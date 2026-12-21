package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A360385 prime(k) such that (k BitXOR prime(k)) is prime, where BitXOR is the binary bitwise XOR.
 * @author Gregory Morse
 */
public class A360385 extends FilterSequence {

  /** Construct the sequence. */
  public A360385() {
    super(1, new A000040(), n -> n.xor(Functions.PRIME_PI.z(n)).abs().isProbablePrime());
  }
}
