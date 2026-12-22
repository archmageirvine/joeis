package irvine.oeis.a403;

import irvine.oeis.recur.MembershipGapSequence;

/**
 * A403091 a(1) = 2; for n &gt; 1, a(n) = a(n-1) + 1 if n is not already in the sequence, a(n) = a(n-1) + 2 if n is in the sequence but n-1 is not, and a(n) = a(n-1) + 3 if both n and n-1 are in the sequence.
 * @author Gregory Morse
 */
public class A403091 extends MembershipGapSequence {

  /** Construct the sequence. */
  public A403091() {
    super(2, seen -> !seen.test(0) ? 1 : seen.test(1) ? 3 : 2);
  }
}
