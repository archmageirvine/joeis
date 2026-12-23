package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175027 Replace prime with its index!.
 * @author Gregory Morse
 */
public class A175027 extends LambdaSequence {

  /** Construct the sequence. */
  public A175027() {
    super(0, n -> Z.valueOf(n).isProbablePrime() ? Functions.PRIME_PI.z(n) : Z.valueOf(n));
  }
}
