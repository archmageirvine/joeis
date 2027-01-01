package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006881;

/**
 * A339004 Numbers of the form prime(x) * prime(y) where x and y are distinct and both even.
 * @author Gregory Morse
 */
public class A339004 extends FilterSequence {

  /** Construct the sequence. */
  public A339004() {
    super(1, new A006881(), k -> Functions.PRIME_PI.z(Functions.LPF.z(k)).isEven() && Functions.PRIME_PI.z(Functions.GPF.z(k)).isEven());
  }
}
