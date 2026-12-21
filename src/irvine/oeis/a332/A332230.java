package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.a003.A003557;
import irvine.oeis.a046.A046523;
import irvine.oeis.a048.A048250;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A332230 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A003557(n), A046523(n), A048250(n)] for all other numbers, except f(2^k) = 0 for k &gt;= 2.
 * @author Gregory Morse
 */
public class A332230 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A332230() {
    super(1, new SimpleTransformSequence(1, new RestrictedGrowthTransformSequence(1, new A003557(), new A046523(), new A048250()), (n, t) -> n >= 4 && Integer.bitCount(n) == 1 ? Z.ZERO : t));
  }
}
