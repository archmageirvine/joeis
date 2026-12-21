package irvine.oeis.a336;

import irvine.oeis.a000.A000265;
import irvine.oeis.a278.A278221;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A336393 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A336467(i) = A336467(j) and A278221(A000265(i)) = A278221(A000265(j)), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A336393 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A336393() {
    super(1, new A336467(), new DirectTransformSequence(1, new A278221(), new A000265()));
  }
}
