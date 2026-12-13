package irvine.oeis.a250;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A250286 Number of permutations p of [n] such that p(i) &gt; p(i+1) iff i == 0 (mod 9).
 * @author Gregory Morse
 */
public class A250286 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A250286() {
    super(i -> i % 9 == 0, false);
  }
}
