package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.gf.WeightedPartitionFactors;

/**
 * A163318 Expansion of g.f.: Product_{k&gt;=1} 1+k*x^k/(1-x^k)^2.
 * @author Gregory Morse
 */
public class A163318 extends WeightedPartitionFactors {

  /** Construct the sequence. */
  public A163318() {
    super(false, (k, r) -> Z.valueOf((long) k * r));
  }
}
