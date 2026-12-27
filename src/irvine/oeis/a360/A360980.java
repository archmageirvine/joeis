package irvine.oeis.a360;

import irvine.oeis.a178.A178757;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A360980 a(n) is the least multiple of n that is an odious number (A000069).
 * @author Gregory Morse
 */
public class A360980 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A360980() {
    super(1, new A178757(), (n, k) -> k.multiply(n));
  }
}
