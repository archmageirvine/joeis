package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A376707 G.f.: Sum_{k&gt;=0} x^(k*(k+1)/2) * Product_{j=1..k} 1/(1 - x^j)^3.
 * @author Gregory Morse
 */
public class A376707 extends PartitionProductSum {

  /** Construct the sequence. */
  public A376707() {
    super(Factor.UNRESTRICTED, j -> 3, k -> (long) k * (k + 1) / 2, k -> k, k -> Z.ONE);
  }
}
