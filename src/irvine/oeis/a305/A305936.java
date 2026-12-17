package irvine.oeis.a305;

import irvine.oeis.HeinzWords;

/**
 * A305936 Irregular triangle whose n-th row is the multiset spanning an initial interval of positive integers with multiplicities equal to the n-th row of A296150 (the prime indices of n in weakly decreasing order).
 * @author Gregory Morse
 */
public class A305936 extends HeinzWords {

  /** Construct the sequence. */
  public A305936() {
    super(1, HeinzWords::word);
  }
}
