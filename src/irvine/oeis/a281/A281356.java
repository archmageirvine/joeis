package irvine.oeis.a281;

import irvine.math.z.Z;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A281356 G.f.: 1 + Sum_{n&gt;=1}  x^(3*n-2) / Product_{k=1..n} (1-x^k).
 * @author Gregory Morse
 */
public class A281356 extends PartitionProductSum {

  /** Construct the sequence. */
  public A281356() {
    super(Factor.UNRESTRICTED, j -> 1, k -> k == 0 ? 0 : 3L * k - 2, k -> k, k -> Z.ONE);
  }
}
