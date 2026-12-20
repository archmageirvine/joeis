package irvine.oeis.a039;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A039924 G.f.: Sum_{k&gt;=0} x^(k^2)*(-1)^k/(Product_{i=1..k} 1-x^i).
 * @author Sean A. Irvine
 */
public class A039924 extends PartitionProductSum {

  /** Construct the sequence. */
  public A039924() {
    super(Factor.UNRESTRICTED, j -> 1, k -> (long) k * k, k -> k, k -> (k & 1) == 0 ? Z.ONE : Z.NEG_ONE);
  }
}
