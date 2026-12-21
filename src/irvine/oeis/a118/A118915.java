package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A118915 Primes p such that (p^2 + 5)/6 is prime.
 * @author Gregory Morse
 */
public class A118915 extends FilterSequence {

  /** Construct the sequence. */
  public A118915() {
    super(1, new A000040(), p -> p.compareTo(Z.THREE) > 0 && p.square().add(5).divide(6).isProbablePrime());
  }
}
