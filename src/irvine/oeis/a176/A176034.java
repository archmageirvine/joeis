package irvine.oeis.a176;

import irvine.oeis.a006.A006881;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A176034 Difference between product of two distinct primes and next perfect square.
 * @author Gregory Morse
 */
public class A176034 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A176034() {
    super(1, new A006881(), k -> k.sqrt().add(1).square().subtract(k));
  }
}
