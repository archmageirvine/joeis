package irvine.oeis.a032;

import irvine.oeis.transform.WindmillSequence;

/**
 * A032202 Sequence (a(n): n &gt;= 1) that shifts left 2 places under the "CIK" (necklace, indistinct, unlabeled) transform and satisfies a(1) = a(2) = 1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A032202 extends WindmillSequence {

  /** Construct the sequence. */
  public A032202() {
    super(2, 1, false);
  }
}
