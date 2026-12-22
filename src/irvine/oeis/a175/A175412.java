package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A175412 Those primes p where p+{the number of divisors of (p+1)} is prime.
 * @author Gregory Morse
 */
public class A175412 extends FilterSequence {

  /** Construct the sequence. */
  public A175412() {
    super(1, new A000040(), n -> n.add(Functions.SIGMA.z(0, n.add(1))).isProbablePrime());
  }
}
