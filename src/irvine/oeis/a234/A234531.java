package irvine.oeis.a234;

import irvine.math.z.Z;
import irvine.oeis.a000.A000326;
import irvine.oeis.prime.ConsecutivePrimeSumFilter;

/**
 * A234531 Pentagonal numbers which are the arithmetic mean of two consecutive primes.
 * @author Gregory Morse
 */
public class A234531 extends ConsecutivePrimeSumFilter {

  /** Construct the sequence. */
  public A234531() {
    super(new A000326(), 2, Z::multiply2);
  }
}
