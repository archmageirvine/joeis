package irvine.oeis.a373;

import irvine.oeis.a007.A007949;
import irvine.oeis.a046.A046523;
import irvine.oeis.a248.A248909;
import irvine.oeis.a343.A343430;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A373593 Lexicographically earliest infinite sequence such that for all i, j &gt;= 1, a(i) = a(j) =&gt; f(i) = f(j), where f(n&lt;=3) = n, and for n &gt; 3, f(n) = [A007949(n), A046523(A248909(n)), A046523(A343430(n))].
 * @author Gregory Morse
 */
public class A373593 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A373593() {
    super(1, new A007949().skip(3).prepend(-1, -2, -3),
      new DirectTransformSequence(1, new A046523(), new A248909()),
      new DirectTransformSequence(1, new A046523(), new A343430()));
  }
}
