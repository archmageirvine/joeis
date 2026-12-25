package irvine.oeis.a117;

import irvine.oeis.recur.DepthWeightedRootedTrees;

/**
 * A117357 Number of rooted trees with total weight n, where the weight of a node at height k is k (with the root considered to be at level 1).
 * @author Gregory Morse
 */
public class A117357 extends DepthWeightedRootedTrees {
  /** Construct the sequence. */
  public A117357() {
    super(1);
  }
}
