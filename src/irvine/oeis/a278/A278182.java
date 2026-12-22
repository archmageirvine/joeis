package irvine.oeis.a278;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A278182 Number of dots in Maya numeral representation of n.
 * @author Gregory Morse
 */
public class A278182 extends LambdaSequence {

  /** Construct the sequence. */
  public A278182() {
    super(0, n ->
      Z.valueOf(n).mod(Z.FIVE).add(new Q(Z.valueOf(n).mod(Z.valueOf(100)), 20).floor()));
  }
}
