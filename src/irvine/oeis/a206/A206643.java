package irvine.oeis.a206;

import irvine.oeis.a000.A000045;
import irvine.oeis.a006.A006577;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A206643 Number of halving and tripling steps to reach 1 in 3x+1 problem applied the Fibonacci numbers.
 * @author Gregory Morse
 */
public class A206643 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A206643() {
    super(1, new A000045().skip(), new A006577()::a);
  }
}
