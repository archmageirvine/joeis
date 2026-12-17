package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A376709 G.f.: Sum_{k&gt;=0} x^(k^2) * Product_{j=1..k} 1/(1 - x^j)^3.
 * @author Gregory Morse
 */
public class A376709 extends PartitionProductSum {

  /** Construct the sequence. */
  public A376709() {
    super(Factor.UNRESTRICTED, j -> 3, k -> (long) k * k, k -> k, k -> Z.ONE);
  }
}
