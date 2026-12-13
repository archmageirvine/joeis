package irvine.oeis.a087;

import irvine.oeis.InverseSequence;
import irvine.oeis.a117.A117929;

/**
 * A087747 Least number expressible as a sum of two distinct primes in exactly n ways.
 * @author Sean A. Irvine
 */
public class A087747 extends InverseSequence {

  /** Construct the sequence. */
  public A087747() {
    super(1, new A117929());
  }
}
