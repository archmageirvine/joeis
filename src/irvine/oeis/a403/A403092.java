package irvine.oeis.a403;

import irvine.oeis.recur.MembershipGapSequence;

/**
 * A403092 a(1) = 3; for n &gt; 1, a(n) = a(n-1) + 1 if either n-5 and n are both already in the sequence, or n-5 is not in the sequence and n-2 is. Otherwise a(n) = a(n-1) + 2.
 * @author Gregory Morse
 */
public class A403092 extends MembershipGapSequence {

  /** Construct the sequence. */
  public A403092() {
    super(3, seen -> (seen.test(5) ? seen.test(0) : seen.test(2)) ? 1 : 2);
  }
}
