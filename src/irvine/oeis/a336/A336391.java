package irvine.oeis.a336;

import irvine.oeis.a331.A331410;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A336391 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A331410(i) = A331410(j) and A336158(i) = A336158(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A336391 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A336391() {
    super(1, new A331410(), new A336158());
  }
}
