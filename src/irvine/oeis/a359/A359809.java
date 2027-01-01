package irvine.oeis.a359;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A359809 Decimal expansion of the positive solution to tanh(x) = x/2.
 * @author Gregory Morse
 */
public class A359809 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A359809() {
    super(1, CR.ONE, CR.TWO,
      x -> x.tanh().multiply(2).subtract(x));
  }
}
