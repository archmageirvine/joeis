package irvine.oeis.a173;

import irvine.oeis.ConsecutiveTripleAvoidance;

/**
 * A173939 The number of permutations of [n] avoiding simultaneously consecutive patterns 132 and 213.
 * @author Gregory Morse
 */
public class A173939 extends ConsecutiveTripleAvoidance {

  /** Construct the sequence. */
  public A173939() {
    super(132, 213);
  }
}
