package irvine.oeis.a250;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A250284 Number of permutations p of [n] such that p(i) &gt; p(i+1) iff i == 0 (mod 7).
 * @author Gregory Morse
 */
public class A250284 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A250284() {
    super(i -> i % 7 == 0, false);
  }
}
