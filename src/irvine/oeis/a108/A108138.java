package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A108138 n to the power of the smallest prime divisor of n.
 * @author Gregory Morse
 */
public class A108138 extends LambdaSequence {

  /** Construct the sequence. */
  public A108138() {
    super(2, n -> Z.valueOf(n).pow(Functions.LPF.l(n)));
  }
}
