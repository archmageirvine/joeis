package irvine.oeis.a328;

import irvine.oeis.a046.A046523;
import irvine.oeis.a327.A327860;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A328388 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(A327860(i)) = A046523(A327860(j)) for all i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A328388 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328388() {
    super(0, new DirectTransformSequence(1, new A046523(), new A327860()).prepend(0));
  }
}
