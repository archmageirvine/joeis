package irvine.oeis.a238;

import java.util.stream.IntStream;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A238665 Primes p such that (p+3)^2+3 is prime but (p+j)^2+j is not prime for all 0&lt;j&lt;3.
 * @author Gregory Morse
 */
public class A238665 extends FilterSequence {

  /** Construct the sequence. */
  public A238665() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(3).square().add(3))
      && IntStream.range(1, 3).noneMatch(j -> ExactPrimePredicate.is(k.add(j).square().add(j))));
  }
}
