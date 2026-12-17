package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A333154 G.f.: Sum_{k&gt;=1} (k^2 * x^(k*(k+1)) / Product_{j=1..k} (1 - x^j)).
 * @author Gregory Morse
 */
public class A333154 extends PartitionProductSum {

  /** Construct the sequence. */
  public A333154() {
    super(Factor.UNRESTRICTED, j -> 1, k -> (long) k * (k + 1), k -> k, k -> Z.valueOf(k).square());
  }
}
