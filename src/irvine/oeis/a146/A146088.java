package irvine.oeis.a146;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A146088 Numbers k with the property that shifting the rightmost digit of k to the left end doubles the number.
 * @author Gregory Morse
 */
public class A146088 extends LambdaSequence {

  /** Construct the sequence. */
  public A146088() {
    super(0, n ->
      (Z.valueOf(n).compareTo(Z.ZERO) > 0) ? new Q(Z.valueOf(10)).pow(new Q(Z.valueOf(n).add(7),
        8).floor().multiply(18).subtract(1).longValueExact()).subtract(2).divide(19).floor().multiply(10)
        .add(1).multiply(Z.valueOf(n).subtract(1).mod(Z.EIGHT).add(2)) : Z.ZERO);
  }
}
