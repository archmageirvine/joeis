package irvine.oeis.a387;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A387718 Smallest divisor d of n such that n/d is deficient, i.e., sigma(n/d) &lt; 2*(n/d).
 * @author Gregory Morse
 */
public class A387718 extends LambdaSequence {

  /** Construct the sequence. */
  public A387718() {
    super(1, n -> DivisorPairFunctions.deficiency(n, false));
  }
}
