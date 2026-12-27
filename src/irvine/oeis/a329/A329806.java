package irvine.oeis.a329;

import irvine.oeis.a001.A001850;
import irvine.oeis.gf.WeightedPartitionFactors;

/**
 * A329806 Expansion of Product_{k&gt;=1} 1 / (1 - 6*x^k + x^(2*k))^(1/2).
 * @author Gregory Morse
 */
public class A329806 extends WeightedPartitionFactors {

  private static final A001850 DELANNOY = new A001850();

  /** Construct the sequence. */
  public A329806() {
    super(false, (k, r) -> DELANNOY.a(r.longValue()));
  }
}
