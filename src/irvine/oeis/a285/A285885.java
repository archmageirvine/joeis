package irvine.oeis.a285;

import irvine.oeis.FilterSequence;
import irvine.oeis.recur.KSumUlam;
import irvine.oeis.recur.UlamMembership;

/**
 * A285885 Ulam numbers n such that 3*n is also an Ulam number.
 * @author Gregory Morse
 */
public class A285885 extends FilterSequence {

  /** Construct the sequence. */
  public A285885() {
    this(new UlamMembership());
  }

  private A285885(final UlamMembership members) {
    super(1, new KSumUlam(2), n -> members.contains(n.multiply(3)));
  }
}
