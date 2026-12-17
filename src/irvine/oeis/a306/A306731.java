package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A306731 Expansion of Sum_{k&gt;=0} x^k * Product_{j=1..k} (1 + x^j)^j.
 * @author Gregory Morse
 */
public class A306731 extends PartitionProductSum {

  /** Construct the sequence. */
  public A306731() {
    super(Factor.DISTINCT, j -> j, k -> k, k -> k, k -> Z.ONE);
  }
}
