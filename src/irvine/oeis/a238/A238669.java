package irvine.oeis.a238;

import java.util.stream.IntStream;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A238669 Primes p such that (p+7)^2+7 is prime but (p+j)^2+j is not prime for all 0&lt;j&lt;7.
 * @author Gregory Morse
 */
public class A238669 extends FilterSequence {

  /** Construct the sequence. */
  public A238669() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(7).square().add(7))
      && IntStream.range(1, 7).noneMatch(j -> ExactPrimePredicate.is(k.add(j).square().add(j))));
  }
}
