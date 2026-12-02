package irvine.oeis.a332;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A332826 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(A332824(i)) = A046523(A332824(j)) for all i, j.
 * @author Gregory Morse
 */
public class A332826 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A332826() {
    super(1, new DirectTransformSequence(1, DirectSequence.create(new A046523()), new A332824()));
  }
}
