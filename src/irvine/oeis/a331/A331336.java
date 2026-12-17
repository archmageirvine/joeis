package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.oeis.Sequence;
import irvine.oeis.gf.LogarithmicDerivative;
import irvine.oeis.gf.PartitionProductSum;
import irvine.oeis.gf.PartitionProductSum.Factor;

/**
 * A331336 L.g.f.: log(Sum_{k&gt;=0} k! * x^k / Product_{j=1..k} (1 - x^j)).
 * @author Gregory Morse
 */
public class A331336 extends LogarithmicDerivative {

  private A331336(final Sequence f) {
    super(1, (n, sum) -> f.next());
    f.next(); // Skip the constant coefficient.
  }

  /** Construct the sequence. */
  public A331336() {
    this(new PartitionProductSum(Factor.UNRESTRICTED, j -> 1, k -> k, k -> k, k -> Functions.FACTORIAL.z(k)));
  }
}
