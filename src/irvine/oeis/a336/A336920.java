package irvine.oeis.a336;

import irvine.oeis.a329.A329697;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A336920 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A329697(n), A331410(n), A336158(n)], for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A336920 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A336920() {
    super(1, new A329697(), new A331410(), new A336158());
  }
}
