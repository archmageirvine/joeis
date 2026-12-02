package irvine.oeis.a335;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A335421 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(A335422(i)) = A046523(A335422(j)) for all i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A335421 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A335421() {
    super(0, new DirectTransformSequence(0, DirectSequence.create(new A046523()), new A335422()));
  }
}
