package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.oeis.gf.WeightedPartitionFactors;

/**
 * A182666 E.g.f.: Product_{n&gt;=1} Sum_{k&gt;=0} (x^k/k!)^n.
 * @author Gregory Morse
 */
public class A182666 extends WeightedPartitionFactors {

  /** Construct the sequence. */
  public A182666() {
    super(true, (k, r) -> Functions.FACTORIAL.z(k * r).divide(Functions.FACTORIAL.z(r).pow(k)));
  }
}
