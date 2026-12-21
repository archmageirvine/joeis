package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A154981 Primes with nonprime smallest digit.
 * @author Gregory Morse
 */
public class A154981 extends FilterSequence {

  /** Construct the sequence. */
  public A154981() {
    super(1, new A000040(), n -> !Functions.DIGIT_MIN.z(10, n).isProbablePrime());
  }
}
