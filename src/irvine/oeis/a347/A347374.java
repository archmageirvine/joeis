package irvine.oeis.a347;

import irvine.oeis.a000.A000593;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A347374 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A331410(i) = A331410(j) and A000593(i) = A000593(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A347374 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A347374() {
    super(1, new A331410(), new A000593());
  }
}
