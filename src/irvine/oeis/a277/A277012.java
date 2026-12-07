package irvine.oeis.a277;

import irvine.oeis.DirectSequence;
import irvine.oeis.a156.A156552;
import irvine.oeis.a276.A276076;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A277012 Factorial base representation of n is rewritten as a base-2 number with each nonzero digit k replaced by
 * a run of k 1's (followed by one extra zero if not the rightmost run of 1's) and with each 0 kept as 0.
 * @author Gregory Morse
 */
public class A277012 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A277012() {
    super(0, DirectSequence.create(new A156552()), new A276076());
  }
}
