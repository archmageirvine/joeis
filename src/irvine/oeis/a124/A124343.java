package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A124343 Number of rooted trees on n nodes with thinning limbs.
 * @author Gregory Morse
 */
public class A124343 extends LambdaSequence {

  /** Construct the sequence. */
  public A124343() {
    super(1, new MonotoneLimbTrees(false, false)::total);
  }
}
