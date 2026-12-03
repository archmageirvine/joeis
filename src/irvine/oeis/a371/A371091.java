package irvine.oeis.a371;

import irvine.oeis.DirectSequence;
import irvine.oeis.a276.A276086;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A371091 Number of 1's in the recursive decomposition of primorial base expansion of n.
 * @author Gregory Morse
 */
public class A371091 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A371091() {
    super(0, DirectSequence.create(new A371090()), new A276086());
  }
}
