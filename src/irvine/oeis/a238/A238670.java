package irvine.oeis.a238;

import java.util.stream.IntStream;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A238670 Primes p such that (p+8)^2+8 is prime but (p+j)^2+j is not prime for all 0&lt;j&lt;8.
 * @author Gregory Morse
 */
public class A238670 extends FilterSequence {

  /** Construct the sequence. */
  public A238670() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(8).square().add(8))
      && IntStream.range(1, 8).noneMatch(j -> ExactPrimePredicate.is(k.add(j).square().add(j))));
  }
}
