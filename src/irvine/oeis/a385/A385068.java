package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A385068 G.f.: Sum_{k&gt;=0} x^k * Product_{j=1..4*k} (1 + x^j).
 * @author Gregory Morse
 */
public class A385068 extends PartitionProductSum {

  /** Construct the sequence. */
  public A385068() {
    super(Factor.DISTINCT, j -> 1, k -> k, k -> 4 * k, k -> Z.ONE);
  }
}
