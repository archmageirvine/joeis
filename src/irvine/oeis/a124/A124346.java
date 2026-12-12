package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A124346 Number of rooted identity trees on n nodes with thinning limbs.
 * @author Gregory Morse
 */
public class A124346 extends LambdaSequence {

  /** Construct the sequence. */
  public A124346() {
    super(1, new MonotoneLimbTrees(false, true)::total);
  }
}
