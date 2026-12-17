package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A376947 G.f.: Sum_{k&gt;=0} 2^k * x^(k*(k+1)) / Product_{j=1..k} (1 - x^j).
 * @author Gregory Morse
 */
public class A376947 extends PartitionProductSum {

  /** Construct the sequence. */
  public A376947() {
    super(Factor.UNRESTRICTED, j -> 1, k -> (long) k * (k + 1), k -> k, k -> Z.ONE.shiftLeft(k));
  }
}
