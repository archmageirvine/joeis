package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A035297 Expansion of sum ( q^n / product( 1-q^k, k=1..5*n), n=0..inf ).
 * @author Sean A. Irvine
 */
public class A035297 extends PartitionProductSum {

  /** Construct the sequence. */
  public A035297() {
    super(Factor.UNRESTRICTED, j -> 1, k -> k, k -> 5 * k, k -> Z.ONE);
  }
}
