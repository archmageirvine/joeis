package irvine.oeis.a373;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a007.A007814;
import irvine.oeis.a065.A065339;
import irvine.oeis.a083.A083025;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A373594 Lexicographically earliest infinite sequence such that for all i, j &gt;= 1, a(i) = a(j) =&gt; f(i) = f(j), where f(n&lt;=3) = n, f(p) = 0 for primes p &gt; 3, and for composite n, f(n) = [A007814(n), A065339(n), A083025(n), A373591(n), A373592(n)].
 * @author Gregory Morse
 */
public class A373594 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A373594() {
    super(1, new SimpleTransformSequence(1, new RestrictedGrowthTransformSequence(1, new A007814(), new A065339(), new A083025(), new A373591(), new A373592()), (n, t) -> n <= 3 ? Z.valueOf(-n) : Predicates.PRIME.is(n) ? Z.ZERO : t));
  }
}
