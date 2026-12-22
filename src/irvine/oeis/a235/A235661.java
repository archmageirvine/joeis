package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A235661 Primes p with p*(p+1) - prime(p) prime.
 * @author Gregory Morse
 */
public class A235661 extends FilterSequence {

  /** Construct the sequence. */
  public A235661() {
    super(1, new A000040(), n -> n.multiply(n.add(1)).subtract(Functions.PRIME.z(n)).isProbablePrime());
  }
}
