package irvine.oeis.a360;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A360941 a(n) is the least multiple of m that is a happy number (A007770).
 * @author Gregory Morse
 */
public class A360941 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A360941() {
    super(1, new A360942(), (n, k) -> k.multiply(n));
  }
}
