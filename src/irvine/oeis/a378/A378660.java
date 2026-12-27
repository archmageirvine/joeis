package irvine.oeis.a378;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A378660 Smallest divisor d of n for which n/d is non-abundant, i.e. sigma(n/d) &lt;= 2*(n/d).
 * @author Gregory Morse
 */
public class A378660 extends LambdaSequence {

  /** Construct the sequence. */
  public A378660() {
    super(1, n -> DivisorPairFunctions.deficiency(n, true));
  }
}
