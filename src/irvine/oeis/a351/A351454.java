package irvine.oeis.a351;

import irvine.oeis.a006.A006530;
import irvine.oeis.a329.A329697;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A351454 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A006530(i) = A006530(j), A329697(i) = A329697(j) and A331410(i) = A331410(j) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A351454 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A351454() {
    super(1, new A006530(), new A329697(), new A331410());
  }
}
