package irvine.oeis.a244;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A244711 Number of n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) 10.
 * @author Gregory Morse
 */
public class A244711 extends LambdaSequence {

  /** Construct the sequence. */
  public A244711() {
    super(11, new MonotoneLimbTrees(false, false, 10).column(10));
  }
}
