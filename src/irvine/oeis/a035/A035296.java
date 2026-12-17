package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A035296 Expansion of sum ( q^n / product( 1-q^k, k=1..4*n), n=0..inf ).
 * @author Sean A. Irvine
 */
public class A035296 extends PartitionProductSum {

  /** Construct the sequence. */
  public A035296() {
    super(Factor.UNRESTRICTED, j -> 1, k -> k, k -> 4 * k, k -> Z.ONE);
  }
}
