package irvine.oeis.a220;

import irvine.oeis.a087.A087225;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A220421 Number of halving and tripling steps to reach the largest value in the Collatz (3x+1) trajectory of n.
 * @author Gregory Morse
 */
public class A220421 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A220421() {
    super(1, new A087225(), u -> u.subtract(1));
  }
}
