package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A385089 G.f.: Sum_{k&gt;=0} x^k * Product_{j=1..3*k} (1 + x^j)/(1 - x^j).
 * @author Gregory Morse
 */
public class A385089 extends PartitionProductSum {

  /** Construct the sequence. */
  public A385089() {
    super(Factor.OVERPARTITION, j -> 1, k -> k, k -> 3 * k, k -> Z.ONE);
  }
}
