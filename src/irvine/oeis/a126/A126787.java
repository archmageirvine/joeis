package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.oeis.gf.WeightedPartitionFactors;

/**
 * A126787 G.f.: B(x)*B(2!*x^2)*B(3!*x^3)*..., where B(x) is g.f. of A000142.
 * @author Gregory Morse
 */
public class A126787 extends WeightedPartitionFactors {

  /** Construct the sequence. */
  public A126787() {
    super(false, (k, r) -> Functions.FACTORIAL.z(k).pow(r).multiply(Functions.FACTORIAL.z(r)));
  }
}
