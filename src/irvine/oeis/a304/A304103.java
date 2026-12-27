package irvine.oeis.a304;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A304103 Restricted growth sequence transform of A304102, a filter sequence related to the proper divisors of n expressed in Fibonacci number system.
 * @author Gregory Morse
 */
public class A304103 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304103() {
    super(1, new A304102());
  }
}
