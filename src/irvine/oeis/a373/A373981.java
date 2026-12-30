package irvine.oeis.a373;

import irvine.oeis.a107.A107463;
import irvine.oeis.a181.A181819;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A373981 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A107463(n), A181819(n), A373247(n)], for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A373981 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A373981() {
    super(1, new A107463().skip(), new A181819(), new A373247());
  }
}
