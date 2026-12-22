package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A101441 n^prime(n+1).
 * @author Gregory Morse
 */
public class A101441 extends LambdaSequence {

  /** Construct the sequence. */
  public A101441() {
    super(0, n -> Z.valueOf(n).pow(Functions.PRIME.z(Z.valueOf(n).add(1))));
  }
}
