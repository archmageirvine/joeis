package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A167460 Primes p such that (p reversed)+6 is also a prime.
 * @author Gregory Morse
 */
public class A167460 extends FilterSequence {

  /** Construct the sequence. */
  public A167460() {
    super(1, new A000040().skip(1), n -> Functions.REVERSE.z(10, n).add(6).isProbablePrime());
  }
}
