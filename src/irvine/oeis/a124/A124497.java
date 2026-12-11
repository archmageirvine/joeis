package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedThinningTrees;

/**
 * A124497 Number of 1-2-3 trees with n edges and with thinning limbs.
 * @author Gregory Morse
 */
public class A124497 extends LambdaSequence {

  /** Construct the sequence. */
  public A124497() {
    super(0, new OrderedThinningTrees(3)::total);
  }
}
