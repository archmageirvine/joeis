package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A350737 Expansion of Sum_{k&gt;=0} (-1)^k * x^(k*(3*k+1)/2) / Product_{j=1..k} (1-x^j).
 * @author Gregory Morse
 */
public class A350737 extends PartitionProductSum {

  /** Construct the sequence. */
  public A350737() {
    super(Factor.UNRESTRICTED, j -> 1, k -> (long) k * (3 * k + 1) / 2, k -> k, k -> (k & 1) == 0 ? Z.ONE : Z.NEG_ONE);
  }
}
