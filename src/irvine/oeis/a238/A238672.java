package irvine.oeis.a238;

import java.util.stream.IntStream;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A238672 Primes p such that (p+10)^2+10 is prime but (p+j)^2+j is not prime for all 0&lt;j&lt;10.
 * @author Gregory Morse
 */
public class A238672 extends FilterSequence {

  /** Construct the sequence. */
  public A238672() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(10).square().add(10))
      && IntStream.range(1, 10).noneMatch(j -> ExactPrimePredicate.is(k.add(j).square().add(j))));
  }
}
