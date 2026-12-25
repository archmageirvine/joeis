package irvine.oeis.a287;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.recur.KSumUlam;
import irvine.oeis.recur.UlamMembership;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A287611 Numbers which are twice an Ulam number but not the sum of two distinct Ulam numbers.
 * @author Gregory Morse
 */
public class A287611 extends FilterSequence {

  /** Construct the sequence. */
  public A287611() {
    this(new UlamMembership());
  }

  private A287611(final UlamMembership members) {
    super(1, new SimpleTransformSequence(1, new KSumUlam(2), Z::multiply2), n -> !members.hasPairs(n.longValueExact(), 1));
  }
}
