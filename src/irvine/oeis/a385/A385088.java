package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A385088 G.f.: Sum_{k&gt;=0} x^k * Product_{j=1..2*k} (1 + x^j)/(1 - x^j).
 * @author Gregory Morse
 */
public class A385088 extends PartitionProductSum {

  /** Construct the sequence. */
  public A385088() {
    super(Factor.OVERPARTITION, j -> 1, k -> k, k -> 2 * k, k -> Z.ONE);
  }
}
