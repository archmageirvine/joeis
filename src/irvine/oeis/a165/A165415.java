package irvine.oeis.a165;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165415 a(n) = the smallest positive integer that contains more digits written in binary than n has written in binary, and which does not contain binary n as a substring in its binary representation.
 * @author Gregory Morse
 */
public class A165415 extends LambdaSequence {

  /** Construct the sequence. */
  public A165415() {
    super(2, n ->
      Z.valueOf(n).equals(Z.TWO) ? Z.SEVEN : (!new Q(Z.valueOf(n)).equals(new Q(Z.TWO)
        .pow(Z.valueOf(Z.valueOf(n).bitLength()).subtract(1).longValueExact())) ? new Q(Z.TWO)
        .pow(Z.valueOf(n).bitLength()).toZ() : new Q(Z.TWO).pow(Z.valueOf(n).bitLength()).add(2).toZ()));
  }
}
