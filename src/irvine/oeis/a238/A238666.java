package irvine.oeis.a238;

import java.util.stream.IntStream;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A238666 Primes p such that (p+4)^2+4 is prime but (p+j)^2+j is not prime for all 0&lt;j&lt;4.
 * @author Gregory Morse
 */
public class A238666 extends FilterSequence {

  /** Construct the sequence. */
  public A238666() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(4).square().add(4))
      && IntStream.range(1, 4).noneMatch(j -> ExactPrimePredicate.is(k.add(j).square().add(j))));
  }
}
