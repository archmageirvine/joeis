package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BalancedReducedTrees;

/**
 * A320160 Number of series-reduced balanced rooted trees whose leaves form an integer partition of n.
 * @author Gregory Morse
 */
public class A320160 extends BalancedReducedTrees {

  /** Construct the sequence. */
  public A320160() {
    super(new LambdaSequence(1, k -> Z.ONE));
  }
}
