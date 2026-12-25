package irvine.oeis.a351;

import irvine.oeis.base.LucasNivenRuns;

/**
 * A351719 Lazy-Lucas-Niven numbers: numbers divisible by the number of terms in their maximal (or lazy) representation in terms of the Lucas numbers (A130311).
 * @author Gregory Morse
 */
public class A351719 extends LucasNivenRuns {

  /** Construct the sequence. */
  public A351719() {
    super(true, 1);
  }
}
