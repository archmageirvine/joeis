package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A333180 G.f.: Sum_{k&gt;=1} (k * x^(k^2) * Product_{j=1..k} (1 + x^j)).
 * @author Gregory Morse
 */
public class A333180 extends PartitionProductSum {

  /** Construct the sequence. */
  public A333180() {
    super(Factor.DISTINCT, j -> 1, k -> (long) k * k, k -> k, k -> Z.valueOf(k));
  }
}
