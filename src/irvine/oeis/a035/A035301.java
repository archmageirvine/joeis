package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A035301 Expansion of Sum_{n&gt;=0} (q^n / Product_{k=1..n+5} (1 - q^k)).
 * @author Sean A. Irvine
 */
public class A035301 extends PartitionProductSum {

  /** Construct the sequence. */
  public A035301() {
    super(Factor.UNRESTRICTED, j -> 1, k -> k, k -> k + 5, k -> Z.ONE);
  }
}
