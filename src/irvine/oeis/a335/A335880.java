package irvine.oeis.a335;

import irvine.oeis.a329.A329697;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A335880 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A329697(i) = A329697(j) and A331410(i) = A331410(j) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A335880 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A335880() {
    super(1, new A329697(), new A331410());
  }
}
