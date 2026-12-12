package irvine.oeis.a250;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A250287 Number of permutations p of [n] such that p(i) &gt; p(i+1) iff i == 0 (mod 10).
 * @author Gregory Morse
 */
public class A250287 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A250287() {
    super(i -> i % 10 == 0, false);
  }
}
