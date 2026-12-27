package irvine.oeis.a334;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.gf.WeightedPartitionFactors;

/**
 * A334385 E.g.f.: Product_{k&gt;=1} (1 + x^(k*(k + 1)/2) / (k*(k + 1)/2)!).
 * @author Gregory Morse
 */
public class A334385 extends WeightedPartitionFactors {

  /** Construct the sequence. */
  public A334385() {
    super(true, (k, r) -> r == 1 && Predicates.TRIANGULAR.is(k) ? Z.ONE : Z.ZERO);
  }
}
