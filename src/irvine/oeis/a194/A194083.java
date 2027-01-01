package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A194083 Expansion of Sum_{n&gt;=0} x^(n*(n+1)/2) * Product_{k=0..n} (1 + x^(k+1)).
 * @author Gregory Morse
 */
public class A194083 extends PartitionProductSum {

  /** Construct the sequence. */
  public A194083() {
    super(Factor.DISTINCT, j -> 1, k -> (long) k * (k + 1) / 2, k -> k + 1, k -> Z.ONE);
  }
}
