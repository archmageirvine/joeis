package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A003475 Expansion of Sum_{k&gt;0} (-1)^(k+1) q^(k^2) / ((1-q)(1-q^3)(1-q^5)...(1-q^(2k-1))).
 * @author Sean A. Irvine
 */
public class A003475 extends PartitionProductSum {

  /** Construct the sequence. */
  public A003475() {
    super(Factor.UNRESTRICTED, j -> j & 1, k -> (long) k * k, k -> 2 * k - 1, k -> (k & 1) == 0 ? Z.NEG_ONE : Z.ONE);
    setOffset(1);
    super.next();
  }
}
