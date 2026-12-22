package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A360383 prime(k) such that (k BitOR prime(k)) is prime, where BitOR is the binary bitwise OR.
 * @author Gregory Morse
 */
public class A360383 extends FilterSequence {

  /** Construct the sequence. */
  public A360383() {
    super(1, new A000040(), n -> n.or(Functions.PRIME_PI.z(n)).abs().isProbablePrime());
  }
}
