package irvine.oeis.a351;

import irvine.oeis.a003.A003557;
import irvine.oeis.a329.A329345;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A351949 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A246277(A329044(i)) = A246277(A329044(j)) and A003557(i) = A003557(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A351949 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A351949() {
    super(1, new A329345(), new A003557());
  }
}
