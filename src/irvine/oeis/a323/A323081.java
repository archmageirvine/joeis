package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A323081 Lexicographically earliest such sequence a that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(p) = -(p mod 4) for primes p, and f(n) = A252463(n) for any other numbers.
 * -(p mod 4) for primes p, and f(n) = A252463(n) for any other numbers.
 * @author Gregory Morse
 */
public class A323081 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323081() {
    this(new A252463());
  }

  private A323081(final A252463 parent) {
    super(1, new CachedSequence(1, n -> Functions.BIG_OMEGA.i(n) == 1 ? Z.valueOf(-n.mod(4)) : parent.a(n)));
  }
}
