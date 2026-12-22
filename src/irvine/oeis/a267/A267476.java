package irvine.oeis.a267;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A267476 Primes p such that 2*p + 1 is abundant.
 * @author Gregory Morse
 */
public class A267476 extends FilterSequence {

  /** Construct the sequence. */
  public A267476() {
    super(1, new A000040(), n ->
      Functions.SIGMA.z(1, n.multiply(2).add(1)).compareTo(n.multiply(2).add(1).multiply(2)) > 0);
  }
}
