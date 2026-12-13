package irvine.oeis.a238;

import java.util.stream.IntStream;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A238668 Primes p such that (p+6)^2+6 is prime but (p+j)^2+j is not prime for all 0&lt;j&lt;6.
 * @author Gregory Morse
 */
public class A238668 extends FilterSequence {

  /** Construct the sequence. */
  public A238668() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(6).square().add(6))
      && IntStream.range(1, 6).noneMatch(j -> ExactPrimePredicate.is(k.add(j).square().add(j))));
  }
}
