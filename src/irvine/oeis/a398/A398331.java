package irvine.oeis.a398;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SuccessionRunCounts;

/**
 * A398331 One-half of the number of permutations p of [n] having exactly five runs of adjacent entries differing by 1.
 * 1.
 * @author Gregory Morse
 */
public class A398331 extends LambdaSequence {

  /** Construct the sequence. */
  public A398331() {
    super(10, new SuccessionRunCounts(5).halfColumn(5));
  }
}
