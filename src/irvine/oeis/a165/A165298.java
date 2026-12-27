package irvine.oeis.a165;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001043;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A165298 Numbers k with property that 14*k is a sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A165298 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A165298() {
    super(1, new FilterSequence(1, new A001043(),
      k -> k.mod(14) == 0), k -> k.divide(14));
  }
}
