package irvine.oeis.a232;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A232997 Number of tilings of a fortress (or Penta-Aztec-Diamond) of order n.
 * @author Gregory Morse
 */
public class A232997 extends LambdaSequence {

  /** Construct the sequence. */
  public A232997() {
    super(0, n ->
      Z.FIVE.pow(new Q(Z.valueOf(n).square(), 4).floor()).multiply(new Q(Z.valueOf(n).add(1), 4).floor()
        .subtract(new Q(n, 4).floor()).add(1)));
  }
}
