package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A306734 Expansion of Sum_{k&gt;=0} x^(k^2) * Product_{j=1..k} (1 + x^j).
 * @author Gregory Morse
 */
public class A306734 extends PartitionProductSum {

  /** Construct the sequence. */
  public A306734() {
    super(Factor.DISTINCT, j -> 1, k -> (long) k * k, k -> k, k -> Z.ONE);
  }
}
