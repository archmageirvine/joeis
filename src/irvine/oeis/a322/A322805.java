package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A322805 Lexicographically earliest such sequence a that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(1)=0, f(2)=1, f(n)=-1 for odd primes, and f(n) = A252463(n) for any other number.
 * f(1)=0, f(2)=1, f(n)=-1 for odd primes, and f(n) = A252463(n) for any other number.
 * @author Gregory Morse
 */
public class A322805 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322805() {
    this(new A252463());
  }

  private A322805(final A252463 parent) {
    super(1, new CachedSequence(1, n -> n.isOne() ? Z.ZERO : n.isOdd() && Functions.BIG_OMEGA.i(n) == 1 ? Z.NEG_ONE : parent.a(n)));
  }
}
