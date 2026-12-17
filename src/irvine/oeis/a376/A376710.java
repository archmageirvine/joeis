package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A376710 G.f.: Sum_{k&gt;=0} x^(k*(k+1)/2) * Product_{j=1..k} 1/(1 - x^j)^4.
 * @author Gregory Morse
 */
public class A376710 extends PartitionProductSum {

  /** Construct the sequence. */
  public A376710() {
    super(Factor.UNRESTRICTED, j -> 4, k -> (long) k * (k + 1) / 2, k -> k, k -> Z.ONE);
  }
}
