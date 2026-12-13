package irvine.oeis.a250;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A250285 Number of permutations p of [n] such that p(i) &gt; p(i+1) iff i == 0 (mod 8).
 * @author Gregory Morse
 */
public class A250285 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A250285() {
    super(i -> i % 8 == 0, false);
  }
}
