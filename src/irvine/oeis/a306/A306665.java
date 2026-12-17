package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.oeis.gf.PartitionProductSum;

/**
 * A306665 Expansion of Sum_{k&gt;=0} k! * x^(k*(k+1)/2) / Product_{j=1..k} (1 - x^j)^j.
 * @author Gregory Morse
 */
public class A306665 extends PartitionProductSum {

  /** Construct the sequence. */
  public A306665() {
    super(Factor.UNRESTRICTED, j -> j, k -> (long) k * (k + 1) / 2, k -> k, k -> Functions.FACTORIAL.z(k));
  }
}
