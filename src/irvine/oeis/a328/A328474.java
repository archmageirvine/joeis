package irvine.oeis.a328;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a276.A276156;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A328474 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(A276156(i)) = A046523(A276156(j)) for all i, j.
 * @author Gregory Morse
 */
public class A328474 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328474() {
    super(1, new DirectTransformSequence(1, DirectSequence.create(new A046523()), new A276156()));
  }
}
