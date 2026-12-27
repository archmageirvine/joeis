package irvine.oeis.a390;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A390792 Number of cyclic edge cuts in the n-necklace graph.
 * @author Gregory Morse
 */
public class A390792 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A390792() {
    super(1, "0,0,96,4264,-137984,-1949696", "1,-202,15744,-596992,11468800,-106561536,377487360");
  }
}
