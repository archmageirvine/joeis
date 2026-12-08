package irvine.oeis.a398;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SuccessionRunCounts;

/**
 * A398330 One-half of the number of permutations p of [n] having exactly four runs of adjacent entries differing by 1.
 * 1.
 * @author Gregory Morse
 */
public class A398330 extends LambdaSequence {

  /** Construct the sequence. */
  public A398330() {
    super(8, new SuccessionRunCounts(4).halfColumn(4));
  }
}
