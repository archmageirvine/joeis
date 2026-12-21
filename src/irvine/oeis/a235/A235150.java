package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A235150 Primes p such that (p reversed) + 9 is also a prime.
 * @author Gregory Morse
 */
public class A235150 extends FilterSequence {

  /** Construct the sequence. */
  public A235150() {
    super(1, new A000040(), n -> Functions.REVERSE.z(10, n).add(9).isProbablePrime());
  }
}
