package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A333141 G.f.: Sum_{k&gt;=1} (k^2 * x^(k^2) / Product_{j=1..k} (1 - x^j)).
 * @author Gregory Morse
 */
public class A333141 extends PartitionProductSum {

  /** Construct the sequence. */
  public A333141() {
    super(Factor.UNRESTRICTED, j -> 1, k -> (long) k * k, k -> k, k -> Z.valueOf(k).square());
  }
}
