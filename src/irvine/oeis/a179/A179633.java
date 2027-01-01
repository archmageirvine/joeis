package irvine.oeis.a179;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A179633 Primes p such that p minus sum of integer of square root of its digits is a prime.
 * @author Gregory Morse
 */
public class A179633 extends FilterSequence {

  /** Construct the sequence. */
  public A179633() {
    super(1, new A000040(), k -> {
      final int sum = k.toString().chars().map(d -> (int) Math.sqrt(d - '0')).sum();
      return k.subtract(sum).isProbablePrime();
    });
  }
}
