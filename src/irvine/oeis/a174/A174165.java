package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A174165 Numbers k for which (prime(k) - 1)^2 +1 is prime.
 * @author Gregory Morse
 */
public class A174165 extends FilterSequence {

  /** Construct the sequence. */
  public A174165() {
    super(1, new A000027(), k -> Functions.PRIME.z(k).subtract(1).square().add(1).isProbablePrime());
  }
}
