package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A306703 Expansion of Sum_{k&gt;=0} x^k / Product_{j=1..k} (1 + x^j)^j.
 * @author Gregory Morse
 */
public class A306703 extends PartitionProductSum {

  /** Construct the sequence. */
  public A306703() {
    super(Factor.ALTERNATING, j -> j, k -> k, k -> k, k -> Z.ONE);
  }
}
