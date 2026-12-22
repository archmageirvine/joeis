package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A192662 Floor-Sqrt transform of (signless) central Stirling numbers of the first kind (A187646).
 * @author Gregory Morse
 */
public class A192662 extends LambdaSequence {

  /** Construct the sequence. */
  public A192662() {
    super(0, n -> Functions.STIRLING1.z(Z.TWO.multiply(n), Z.valueOf(n)).abs().sqrt());
  }
}
