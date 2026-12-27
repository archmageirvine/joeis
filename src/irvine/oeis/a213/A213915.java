package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.recur.FixedWindowSums;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A213915 n^2 is a sum of 11 consecutive primes.
 * @author Gregory Morse
 */
public class A213915 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A213915() {
    super(1, new FilterSequence(new FixedWindowSums(new A000040(), 11), FilterSequence.SQUARE), Z::sqrt);
  }
}
