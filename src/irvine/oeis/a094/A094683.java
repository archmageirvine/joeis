package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A094683 Juggler sequence: if n mod 2 = 0 then floor(sqrt(n)) else floor(n^(3/2)).
 * @author Gregory Morse
 */
public class A094683 extends LambdaSequence {

  /** Construct the sequence. */
  public A094683() {
    super(0, n ->
      !Z.valueOf(n).mod(Z.TWO).isZero() ? Functions.SQRT.z(Z.valueOf(n).pow(3)) : Functions.SQRT.z(n));
  }
}
