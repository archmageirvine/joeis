package irvine.oeis.a403;

import irvine.oeis.recur.MembershipGapSequence;

/**
 * A403089 a(1) = 1; for n &gt; 1, a(n) = a(n-1) + 2 if n is not already in the sequence, a(n) = a(n-1) + 1 if n is in the sequence but n-2 is not, and a(n) = a(n-1) + 3 if both n and n-2 are in the sequence.
 * @author Gregory Morse
 */
public class A403089 extends MembershipGapSequence {

  /** Construct the sequence. */
  public A403089() {
    super(1, seen -> !seen.test(0) ? 2 : seen.test(2) ? 3 : 1);
  }
}
