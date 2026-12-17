package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A377081 G.f.: Sum_{k&gt;=1} x^(3*k^2) * Product_{j=1..k} (1 + x^j).
 * @author Gregory Morse
 */
public class A377081 extends PartitionProductSum {

  /** Construct the sequence. */
  public A377081() {
    super(Factor.DISTINCT, j -> 1, k -> 3L * k * k, k -> k, k -> k == 0 ? Z.ZERO : Z.ONE);
  }
}
