package irvine.oeis.a328;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a276.A276087;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A328395 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(A276087(i)) = A046523(A276087(j)) for all i, j.
 * @author Gregory Morse
 */
public class A328395 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328395() {
    super(0, new DirectTransformSequence(0, DirectSequence.create(new A046523()), new A276087()));
  }
}
