package irvine.oeis.a335;

import irvine.oeis.a325.A325770;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A335519 Number of contiguous divisors of n.
 * @author Gregory Morse
 */
public class A335519 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A335519() {
    super(1, new A325770(), t -> t.add(1));
  }
}
