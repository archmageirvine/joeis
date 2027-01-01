package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A108139 n to the power of the largest prime divisor of n.
 * @author Gregory Morse
 */
public class A108139 extends LambdaSequence {

  /** Construct the sequence. */
  public A108139() {
    super(2, n -> Z.valueOf(n).pow(Functions.GPF.l(n)));
  }
}
