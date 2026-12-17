package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A306708 Expansion of Sum_{k&gt;=0} x^(k^2) / Product_{j=1..k} (1 + x^j)^j.
 * @author Gregory Morse
 */
public class A306708 extends PartitionProductSum {

  /** Construct the sequence. */
  public A306708() {
    super(Factor.ALTERNATING, j -> j, k -> (long) k * k, k -> k, k -> Z.ONE);
  }
}
