package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;

/**
 * A180406 Primes p from sequence A180404 whose reverse is also a prime.
 * @author Gregory Morse
 */
public class A180406 extends FilterSequence {

  /** Construct the sequence. */
  public A180406() {
    super(1, new A180404(), n -> Functions.REVERSE.z(n).isProbablePrime());
  }
}
