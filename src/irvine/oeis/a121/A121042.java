package irvine.oeis.a121;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A121042 Smallest divisor of n that is also contained in the decimal representation of n.
 * @author Gregory Morse
 */
public class A121042 extends LambdaSequence {

  /** Construct the sequence. */
  public A121042() {
    super(1, n -> DecimalDivisorFunctions.smallestSubstring(n));
  }
}
