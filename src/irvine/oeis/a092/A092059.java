package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A092059 Primes in A092058.
 * @author Gregory Morse
 */
public class A092059 extends FilterSequence {

  /** Construct the sequence. */
  public A092059() {
    super(0, new A000040(), n -> Functions.PRIME.z(n).square().multiply(2).subtract(1).isProbablePrime());
  }
}
