package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A334626 G.f.: Sum_{k&gt;=0} x^(k^3) / Product_{j=1..k^3} (1 - x^j).
 * @author Gregory Morse
 */
public class A334626 extends PartitionProductSum {

  /** Construct the sequence. */
  public A334626() {
    super(Factor.UNRESTRICTED, j -> 1, k -> (long) k * k * k, k -> k * k * k, k -> Z.ONE);
  }
}
