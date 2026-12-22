package irvine.oeis.a243;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A243012 Odd primes p such that neither p - 4 nor p + 4 is prime.
 * @author Gregory Morse
 */
public class A243012 extends FilterSequence {

  /** Construct the sequence. */
  public A243012() {
    super(1, new A000040(), n -> (!n.subtract(4).abs().isProbablePrime()) && (!n.add(4).isProbablePrime()));
  }
}
