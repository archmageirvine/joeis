package irvine.oeis.a393;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A393060 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A393059(i) = A393059(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A393060 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A393060() {
    super(1, new A393059());
  }
}
