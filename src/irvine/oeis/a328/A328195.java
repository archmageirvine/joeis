package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A328195 Maximum length of a divisibility chain of consecutive divisors of n greater than 1.
 * @author Gregory Morse
 */
public class A328195 extends LambdaSequence {

  /** Construct the sequence. */
  public A328195() {
    super(1, n -> Z.valueOf(DivisorPairFunctions.chain(n, false)));
  }
}
