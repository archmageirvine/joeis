package irvine.oeis.a317;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A317909 Primes p such that prime(p) + p + 1 is prime.
 * @author Gregory Morse
 */
public class A317909 extends FilterSequence {

  /** Construct the sequence. */
  public A317909() {
    super(1, new A000040(), n -> n.add(Functions.PRIME.z(n)).add(1).isProbablePrime());
  }
}
