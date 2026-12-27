package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.WeightedPartitionFactors;

/**
 * A270669 E.g.f.: Product_{k&gt;=1} (1 + sinh(k*x^k)).
 * @author Gregory Morse
 */
public class A270669 extends WeightedPartitionFactors {

  /** Construct the sequence. */
  public A270669() {
    super(true, (k, r) -> (r & 1) == 0 ? Z.ZERO : Z.valueOf(k).pow(r).multiply(Functions.FACTORIAL.z(k * r)).divide(Functions.FACTORIAL.z(r)));
  }
}
