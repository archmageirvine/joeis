package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A339862 Primes p such that p + sigma(p-1) is prime.
 * @author Gregory Morse
 */
public class A339862 extends FilterSequence {

  /** Construct the sequence. */
  public A339862() {
    super(1, new A000040(), n -> n.add(Functions.SIGMA.z(1, n.subtract(1))).isProbablePrime());
  }
}
