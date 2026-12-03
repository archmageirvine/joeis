package irvine.oeis.a361;

import irvine.oeis.DirectSequence;
import irvine.oeis.a067.A067742;
import irvine.oeis.a174.A174973;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A361208 Number of middle divisors of the n-th number whose divisors increase by a factor of 2 or less.
 * @author Gregory Morse
 */
public class A361208 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A361208() {
    super(1, DirectSequence.create(new A067742()), new A174973());
  }
}
