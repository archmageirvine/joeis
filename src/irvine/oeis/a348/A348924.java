package irvine.oeis.a348;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348924 Paschal full moon dates expressed as days after March 21 (Gregorian calendar).
 * @author Gregory Morse
 */
public class A348924 extends LambdaSequence {

  /** Construct the sequence. */
  public A348924() {
    super(0, n -> {
      final Z v0 = new Q(n, 100).floor();
      final Z v1 = new Q(n, 400).floor();
      final Z v2 = Z.valueOf(n).mod(Z.valueOf(19));
      final Z v3 = v2.multiply(19).add(15).add(new Q(v0.multiply(17).add(11), 25).subtract(v1).floor()).mod(Z.valueOf(30));
      return (((v2.compareTo(Z.valueOf(10)) > 0) && v3.equals(Z.valueOf(28))) || v3.equals(Z.valueOf(29))) ? v3
        .subtract(1) : v3;
    });
  }
}
