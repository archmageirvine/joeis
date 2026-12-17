package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A376711 G.f.: Sum_{k&gt;=0} x^(k*(k+1)) * Product_{j=1..k} 1/(1 - x^j)^4.
 * @author Gregory Morse
 */
public class A376711 extends PartitionProductSum {

  /** Construct the sequence. */
  public A376711() {
    super(Factor.UNRESTRICTED, j -> 4, k -> (long) k * (k + 1), k -> k, k -> Z.ONE);
  }
}
