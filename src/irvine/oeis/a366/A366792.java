package irvine.oeis.a366;

import irvine.oeis.a365.A365425;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366792 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A365425(i) = A365425(j) and A366787(i) = A366787(j) for all i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A366792 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366792() {
    super(0, new A365425(), new A366787());
  }
}
