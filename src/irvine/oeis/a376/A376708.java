package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A376708 G.f.: Sum_{k&gt;=0} x^(k*(k+1)) * Product_{j=1..k} 1/(1 - x^j)^3.
 * @author Gregory Morse
 */
public class A376708 extends PartitionProductSum {

  /** Construct the sequence. */
  public A376708() {
    super(Factor.UNRESTRICTED, j -> 3, k -> (long) k * (k + 1), k -> k, k -> Z.ONE);
  }
}
