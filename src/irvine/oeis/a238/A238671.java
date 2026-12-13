package irvine.oeis.a238;

import java.util.stream.IntStream;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A238671 Primes p such that (p+9)^2+9 is prime but (p+j)^2+j is not prime for all 0&lt;j&lt;9.
 * @author Gregory Morse
 */
public class A238671 extends FilterSequence {

  /** Construct the sequence. */
  public A238671() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(9).square().add(9))
      && IntStream.range(1, 9).noneMatch(j -> ExactPrimePredicate.is(k.add(j).square().add(j))));
  }
}
