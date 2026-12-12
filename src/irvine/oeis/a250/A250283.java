package irvine.oeis.a250;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A250283 Number of permutations p of [n] such that p(i) &gt; p(i+1) iff i == 0 (mod 6).
 * @author Gregory Morse
 */
public class A250283 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A250283() {
    super(i -> i % 6 == 0, false);
  }
}
