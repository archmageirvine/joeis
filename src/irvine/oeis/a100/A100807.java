package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A100807 Primes p such that either (or both) p-10 or p+10 are primes.
 * @author Gregory Morse
 */
public class A100807 extends FilterSequence {

  /** Construct the sequence. */
  public A100807() {
    super(1, new A000040(), p -> p.add(10).isProbablePrime() || (p.compareTo(Z.TEN) > 0 && p.subtract(10).isProbablePrime()));
  }
}
