package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A121756 Primes p such that sum of first p primes divides product of first p primes.
 * @author Gregory Morse
 */
public class A121756 extends FilterSequence {

  /** Construct the sequence. */
  public A121756() {
    super(1, new A000040(), n ->
      new Q(Integers.SINGLETON.product(1, n.longValueExact(), k -> Functions.PRIME.z(k)),
        Integers.SINGLETON.sum(1, n.longValueExact(), k -> Functions.PRIME.z(k))).isInteger());
  }
}
