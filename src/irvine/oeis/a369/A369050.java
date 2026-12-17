package irvine.oeis.a369;

import irvine.oeis.PrependSequence;
import irvine.oeis.a003.A003415;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A369050 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(1) = 1, and for n&gt;1, f(n) = [A003415(n), A369049(n)], for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A369050 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A369050() {
    super(1, new PrependSequence(new A003415().skip(2), -1), new PrependSequence(new A369049(), -1));
  }
}
