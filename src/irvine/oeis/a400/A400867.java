package irvine.oeis.a400;

import irvine.oeis.FilterSequence;
import irvine.oeis.recur.KSumUlam;
import irvine.oeis.recur.UlamMembership;

/**
 * A400867 Numbers k such that k and k+2 are both Ulam numbers.
 * @author Gregory Morse
 */
public class A400867 extends FilterSequence {

  /** Construct the sequence. */
  public A400867() {
    this(new UlamMembership());
  }

  private A400867(final UlamMembership members) {
    super(1, new KSumUlam(2), n -> members.contains(n.add(2)));
  }
}
