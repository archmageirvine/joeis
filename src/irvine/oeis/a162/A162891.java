package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.oeis.gf.WeightedPartitionFactors;

/**
 * A162891 Expansion of 1 / Product_{k&gt;=1} (1-x^k-x^(2*k)).
 * @author Gregory Morse
 */
public class A162891 extends WeightedPartitionFactors {

  /** Construct the sequence. */
  public A162891() {
    super(false, (k, r) -> Functions.FIBONACCI.z(r + 1));
  }
}
