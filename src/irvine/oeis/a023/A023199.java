package irvine.oeis.a023;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RoughAbundancy;

/**
 * A023199 a(n) is the least k with sigma(k) &gt;= n*k.
 * @author Gregory Morse
 */
public class A023199 extends LambdaSequence {

  /** Construct the sequence. */
  public A023199() {
    super(1, n -> RoughAbundancy.least(0, n, false));
  }
}
