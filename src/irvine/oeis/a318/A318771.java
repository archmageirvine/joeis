package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A318771 Expansion of Sum_{k&gt;=0} x^(k^2) / Product_{j=1..k} (1 - x^j)^j.
 * @author Gregory Morse
 */
public class A318771 extends PartitionProductSum {

  /** Construct the sequence. */
  public A318771() {
    super(Factor.UNRESTRICTED, j -> j, k -> (long) k * k, k -> k, k -> Z.ONE);
  }
}
