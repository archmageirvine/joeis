package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A236568 Primes p with prime(p + 2) + 2 prime.
 * @author Gregory Morse
 */
public class A236568 extends FilterSequence {

  /** Construct the sequence. */
  public A236568() {
    super(1, new A000040(), n -> Functions.PRIME.z(n.add(2)).add(2).isProbablePrime());
  }
}
