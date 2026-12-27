package irvine.oeis.a200;

import irvine.math.function.Functions;
import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A200473 Irregular triangle read by rows: T(n,k) = number of ways to assign n people to d_k unlabeled groups of equal size (where d_k is the k-th divisor of n).
 * @author Gregory Morse
 */
public class A200473 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A200473() {
    super(1, 1, n -> map(divisors(n), d -> Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(n / d.longValueExact()).pow(d.intValueExact()).multiply(Functions.FACTORIAL.z(d)))));
  }
}
