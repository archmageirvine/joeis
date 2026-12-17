package irvine.oeis.a057;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A057738 Primes p such that 3^p + 2 is prime.
 * @author Georg Fischer
 */
public class A057738 extends FilterSequence {

  /** Construct the sequence. */
  public A057738() {
    super(1, new A000040(), p -> Z.THREE.pow(p).add(2).isProbablePrime());
  }
}
