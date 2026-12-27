package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A328162 Maximum length of a divisibility chain of consecutive divisors of n.
 * @author Gregory Morse
 */
public class A328162 extends LambdaSequence {

  /** Construct the sequence. */
  public A328162() {
    super(1, n -> Z.valueOf(DivisorPairFunctions.chain(n, true)));
  }
}
