package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A333179 G.f.: Sum_{k&gt;=0} (x^(k*(k+1)) * Product_{j=1..k} (1 + x^j)).
 * @author Gregory Morse
 */
public class A333179 extends PartitionProductSum {

  /** Construct the sequence. */
  public A333179() {
    super(Factor.DISTINCT, j -> 1, k -> (long) k * (k + 1), k -> k, k -> Z.ONE);
  }
}
