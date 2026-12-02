package irvine.oeis.a373;

import irvine.oeis.a003.A003415;
import irvine.oeis.a085.A085731;
import irvine.oeis.a181.A181819;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A373980 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A003415(n), A085731(n), A181819(n), A373247(n)], for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A373980 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A373980() {
    super(1, new A003415().skip(1), new A085731(), new A181819(), new A373247());
  }
}
