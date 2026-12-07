package irvine.oeis.a374;

import irvine.oeis.a003.A003415;
import irvine.oeis.a007.A007814;
import irvine.oeis.a007.A007949;
import irvine.oeis.a085.A085731;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A374040 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A003415(n), A085731(n), A007814(n), A007949(n)], for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A374040 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A374040() {
    super(1, new A003415().skip(1), new A085731(), new A007814(), new A007949());
  }
}
