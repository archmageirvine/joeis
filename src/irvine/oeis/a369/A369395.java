package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A369395 AGM transform of the even positive numbers.
 * @author Gregory Morse
 */
public class A369395 extends LambdaSequence {

  /** Construct the sequence. */
  public A369395() {
    super(1, n -> Z.valueOf(n).pow(n).multiply(Z.valueOf(n).add(1).pow(n).subtract(Functions.FACTORIAL.z(n).shiftLeft(n))));
  }
}
