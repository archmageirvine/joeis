package irvine.oeis.a287;

import irvine.oeis.FilterSequence;
import irvine.oeis.recur.KSumUlam;
import irvine.oeis.recur.UlamMembership;

/**
 * A287613 Ulam numbers u such that 5*u is also an Ulam number.
 * @author Gregory Morse
 */
public class A287613 extends FilterSequence {

  /** Construct the sequence. */
  public A287613() {
    this(new UlamMembership());
  }

  private A287613(final UlamMembership members) {
    super(1, new KSumUlam(2), n -> members.contains(n.multiply(5)));
  }
}
