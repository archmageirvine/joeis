package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.a287.A287965;

/**
 * A380448 Least primes which can be represented as the sum of distinct positive cubes in exactly n ways, or 0 if no such prime exists.
 * @author Gregory Morse
 */
public class A380448 extends A287965 {

  /** Construct the sequence. */
  public A380448() {
    super(k -> k * k * k, k -> Z.valueOf(k).isPrime(), 4);
  }
}
