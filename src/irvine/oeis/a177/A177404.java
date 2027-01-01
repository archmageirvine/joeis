package irvine.oeis.a177;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A177404 Numbers n such that n^2 minus (sum of the squares of the proper divisors of n) is a prime number.
 * @author Gregory Morse
 */
public class A177404 extends FilterSequence {

  /** Construct the sequence. */
  public A177404() {
    super(1, new A000027(), n -> n.square().multiply2().subtract(Jaguar.factor(n).sigma2()).isProbablePrime());
  }
}
