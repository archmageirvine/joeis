package irvine.oeis.a402;

import irvine.oeis.Combiner;
import irvine.oeis.a024.A024816;

/**
 * A402700 Sum of the numbers k &lt; n not dividing n such that gcd(n,k) is nonprime.
 * @author Sean A. Irvine
 */
public class A402700 extends Combiner {

  /** Construct the sequence. */
  public A402700() {
    super(1, new A024816(), new A402741(), SUBTRACT);
  }
}
