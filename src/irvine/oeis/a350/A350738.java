package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A350738 Expansion of Sum_{k&gt;=0} (-1)^k * x^(k^2) * Product_{j=1..k} (1+x^j).
 * @author Gregory Morse
 */
public class A350738 extends PartitionProductSum {

  /** Construct the sequence. */
  public A350738() {
    super(Factor.DISTINCT, j -> 1, k -> (long) k * k, k -> k, k -> (k & 1) == 0 ? Z.ONE : Z.NEG_ONE);
  }
}
