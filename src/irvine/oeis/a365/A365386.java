package irvine.oeis.a365;

import irvine.oeis.a331.A331410;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A365386 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A331410(i) = A331410(j) and A365385(i) = A365385(j) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A365386 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A365386() {
    super(1, new A331410(), new A365385().skip(1));
  }
}
