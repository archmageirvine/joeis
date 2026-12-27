package irvine.oeis.a361;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A361943 a(n) is the least multiple of n whose binary expansion is an abelian square (A272653).
 * @author Gregory Morse
 */
public class A361943 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A361943() {
    super(1, new A361944(), (n, k) -> k.multiply(n));
  }
}
