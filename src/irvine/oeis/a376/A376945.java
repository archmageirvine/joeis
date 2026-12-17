package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A376945 G.f.: Sum_{k&gt;=0} 2^k * x^(k^2) * Product_{j=1..k} (1 + x^j).
 * @author Gregory Morse
 */
public class A376945 extends PartitionProductSum {

  /** Construct the sequence. */
  public A376945() {
    super(Factor.DISTINCT, j -> 1, k -> (long) k * k, k -> k, k -> Z.ONE.shiftLeft(k));
  }
}
