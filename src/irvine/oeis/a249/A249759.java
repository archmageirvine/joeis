package irvine.oeis.a249;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A249759 Primes p such that sigma(p-1) is a prime q.
 * @author Gregory Morse
 */
public class A249759 extends FilterSequence {

  /** Construct the sequence. */
  public A249759() {
    super(1, new A000040(), p -> Functions.SIGMA1.z(p.subtract(1)).isProbablePrime());
  }
}
