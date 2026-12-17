package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A306706 Expansion of Sum_{k&gt;=0} x^(k*(k+1)/2) / Product_{j=1..k} (1 + x^j)^j.
 * @author Gregory Morse
 */
public class A306706 extends PartitionProductSum {

  /** Construct the sequence. */
  public A306706() {
    super(Factor.ALTERNATING, j -> j, k -> (long) k * (k + 1) / 2, k -> k, k -> Z.ONE);
  }
}
