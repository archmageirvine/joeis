package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A306664 Expansion of  Sum_{k&gt;=0} x^(k*(k+1)) / Product_{j=1..k} (1 - x^j)^j.
 * @author Gregory Morse
 */
public class A306664 extends PartitionProductSum {

  /** Construct the sequence. */
  public A306664() {
    super(Factor.UNRESTRICTED, j -> j, k -> (long) k * (k + 1), k -> k, k -> Z.ONE);
  }
}
