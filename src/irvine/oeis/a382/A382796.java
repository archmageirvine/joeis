package irvine.oeis.a382;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.recur.UlamMembership;

/**
 * A382796 Numbers that can be represented as the sum of two distinct Ulam numbers in more than one way.
 * @author Gregory Morse
 */
public class A382796 extends FilterSequence {

  /** Construct the sequence. */
  public A382796() {
    this(new UlamMembership());
  }

  private A382796(final UlamMembership members) {
    super(1, new A000027(), n -> members.hasPairs(n.longValueExact(), 2));
  }
}
