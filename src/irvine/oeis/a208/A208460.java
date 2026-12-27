package irvine.oeis.a208;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A208460 Triangle read by rows: T(n,k) = n minus the k-th proper divisor of n.
 * @author Gregory Morse
 */
public class A208460 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A208460() {
    super(2, 2, n -> map(proper(divisors(n)), d -> Z.valueOf(n).subtract(d)));
  }
}
