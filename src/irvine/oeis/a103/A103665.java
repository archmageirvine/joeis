package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A103665 Primes p such that the number of divisors of p-1 is greater than the number of divisors of p+1.
 * @author Gregory Morse
 */
public class A103665 extends FilterSequence {

  /** Construct the sequence. */
  public A103665() {
    super(1, new A000040(), n ->
      Functions.SIGMA.z(0, n.subtract(1)).compareTo(Functions.SIGMA.z(0, n.add(1))) > 0);
  }
}
