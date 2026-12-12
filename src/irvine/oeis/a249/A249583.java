package irvine.oeis.a249;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A249583 Number of permutations p of [n] such that p(i) &gt; p(i+1) iff i == 2 (mod 3).
 * @author Gregory Morse
 */
public class A249583 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A249583() {
    super(i -> i % 3 == 2, false);
  }
}
