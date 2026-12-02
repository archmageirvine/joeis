package irvine.oeis.a336;

import irvine.oeis.a278.A278222;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A336394 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A278222(i) = A278222(j) and A331410(i) = A331410(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A336394 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A336394() {
    super(1, new A278222().skip(1), new A331410());
  }
}
