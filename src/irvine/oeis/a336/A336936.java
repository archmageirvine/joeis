package irvine.oeis.a336;

import irvine.oeis.a007.A007733;
import irvine.oeis.a329.A329697;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A336936 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A007733(n), A329697(n), A331410(n)], for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A336936 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A336936() {
    super(1, new A007733(), new A329697(), new A331410());
  }
}
