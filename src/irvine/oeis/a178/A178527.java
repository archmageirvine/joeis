package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A178527 Primes p such that either p - 2 or p + 2 has more than two distinct prime divisors.
 * @author Gregory Morse
 */
public class A178527 extends FilterSequence {

  /** Construct the sequence. */
  public A178527() {
    super(1, new A000040(), n ->
      (Functions.OMEGA.z(n.subtract(2)).compareTo(Z.valueOf(2)) > 0) || (Functions.OMEGA.z(n.add(2))
        .compareTo(Z.valueOf(2)) > 0));
  }
}
