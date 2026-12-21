package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327470 Maximum valency of the central line in a certain smooth 2D-polarized K3-surface in P^{n+1}.
 * @author Gregory Morse
 */
public class A327470 extends LambdaSequence {

  /** Construct the sequence. */
  public A327470() {
    super(2, n ->
      (Z.valueOf(n).compareTo(Z.valueOf(11)) > 0) ? Z.FOUR : ((Z.valueOf(n)
        .compareTo(Z.SIX) > 0) ? Z.FIVE : ((Z.valueOf(n).compareTo(Z.TWO) > 0) ? Z.valueOf(12)
        .subtract(n) : Z.valueOf(12))));
  }
}
