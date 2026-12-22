package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A122259 Primes p such that p - 1 is not 3-smooth.
 * @author Gregory Morse
 */
public class A122259 extends FilterSequence {

  /** Construct the sequence. */
  public A122259() {
    super(1, new A000040(), n ->
      !new Q(n.subtract(1)).equals(new Q(Z.valueOf(2)).pow(Functions.VALUATION.z(n.subtract(1),
        Z.valueOf(2)).longValueExact()).multiply(new Q(Z.valueOf(3)).pow(Functions.VALUATION.z(n
        .subtract(1), Z.valueOf(3)).longValueExact()))));
  }
}
