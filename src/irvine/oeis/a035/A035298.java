package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A035298 Expansion of sum ( q^n / product( 1-q^k, k=1..6*n), n=0..inf ).
 * @author Sean A. Irvine
 */
public class A035298 extends PartitionProductSum {

  /** Construct the sequence. */
  public A035298() {
    super(Factor.UNRESTRICTED, j -> 1, k -> k, k -> 6 * k, k -> Z.ONE);
  }
}
