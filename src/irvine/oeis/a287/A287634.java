package irvine.oeis.a287;

import irvine.oeis.FilterSequence;
import irvine.oeis.recur.KSumUlam;
import irvine.oeis.recur.UlamMembership;

/**
 * A287634 Ulam numbers k such that 4*k and 16*k are also Ulam numbers.
 * @author Gregory Morse
 */
public class A287634 extends FilterSequence {

  /** Construct the sequence. */
  public A287634() {
    this(new UlamMembership());
  }

  private A287634(final UlamMembership members) {
    super(1, new KSumUlam(2), n -> members.contains(n.multiply(4)) && members.contains(n.multiply(16)));
  }
}
