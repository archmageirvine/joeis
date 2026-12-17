package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A306911 Expansion of Sum_{k&gt;=0} x^(k^2) * Product_{j=1..k} (1 + x^j)^j.
 * @author Gregory Morse
 */
public class A306911 extends PartitionProductSum {

  /** Construct the sequence. */
  public A306911() {
    super(Factor.DISTINCT, j -> j, k -> (long) k * k, k -> k, k -> Z.ONE);
  }
}
