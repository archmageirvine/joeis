package irvine.oeis.a287;

import irvine.oeis.FilterSequence;
import irvine.oeis.recur.KSumUlam;
import irvine.oeis.recur.UlamMembership;

/**
 * A287612 Ulam numbers k such that 4*k is also an Ulam number.
 * @author Gregory Morse
 */
public class A287612 extends FilterSequence {

  /** Construct the sequence. */
  public A287612() {
    this(new UlamMembership());
  }

  private A287612(final UlamMembership members) {
    super(1, new KSumUlam(2), n -> members.contains(n.multiply(4)));
  }
}
