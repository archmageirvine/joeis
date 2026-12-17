package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A376852 G.f.: Sum_{k&gt;=0} x^(k*(k+1)) * Product_{j=1..k} ((1 + x^j)/(1 - x^j))^2.
 * @author Gregory Morse
 */
public class A376852 extends PartitionProductSum {

  /** Construct the sequence. */
  public A376852() {
    super(Factor.OVERPARTITION, j -> 2, k -> (long) k * (k + 1), k -> k, k -> Z.ONE);
  }
}
