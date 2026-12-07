package irvine.oeis.a365;

import irvine.oeis.a336.A336158;
import irvine.oeis.a364.A364255;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A365392 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j) for all i, j &gt;= 1, where f(n) = [A336158(n), A364255(n), A365425(n)].
 * @author Gregory Morse
 */
public class A365392 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A365392() {
    super(1, new A336158(), new A364255().skip(1), new A365425().skip(1));
  }
}
