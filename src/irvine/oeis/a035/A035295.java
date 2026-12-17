package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A035295 Expansion of sum ( q^n / product( 1-q^k, k=1..3*n), n=0..inf ).
 * @author Sean A. Irvine
 */
public class A035295 extends PartitionProductSum {

  /** Construct the sequence. */
  public A035295() {
    super(Factor.UNRESTRICTED, j -> 1, k -> k, k -> 3 * k, k -> Z.ONE);
  }
}
