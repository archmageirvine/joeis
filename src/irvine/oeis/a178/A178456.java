package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A178456 Primes p such that p-1 or p+1 has more than two distinct prime divisors.
 * @author Gregory Morse
 */
public class A178456 extends FilterSequence {

  /** Construct the sequence. */
  public A178456() {
    super(1, new A000040(), n ->
      (Functions.OMEGA.z(n.subtract(1)).compareTo(Z.valueOf(2)) > 0) || (Functions.OMEGA.z(n.add(1))
        .compareTo(Z.valueOf(2)) > 0));
  }
}
