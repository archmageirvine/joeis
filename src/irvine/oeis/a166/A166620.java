package irvine.oeis.a166;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a105.A105720;

/**
 * A166620 Positions of primes in A105720.
 * @author Gregory Morse
 */
public class A166620 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A166620() {
    super(1, 1, new A105720(), FilterSequence.PRIME);
  }
}
