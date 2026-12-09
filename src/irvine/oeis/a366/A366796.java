package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366796 Lexicographically  earliest infinite sequence such that a(i) = a(j) =&gt; A366795(i) = A366795(j) for all i, j &gt;= 0.
 * i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A366796 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366796() {
    super(0, new A366795());
  }
}
