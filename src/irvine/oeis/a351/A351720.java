package irvine.oeis.a351;

import irvine.oeis.base.LucasNivenRuns;

/**
 * A351720 Numbers k such that k and k + 1 are both lazy-Lucas-Niven numbers (A351719).
 * @author Gregory Morse
 */
public class A351720 extends LucasNivenRuns {

  /** Construct the sequence. */
  public A351720() {
    super(true, 2);
  }
}
