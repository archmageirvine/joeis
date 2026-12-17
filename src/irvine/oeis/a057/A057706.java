package irvine.oeis.a057;

import irvine.oeis.a088.A088256;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A057706 Smaller of twin primes whose average is a primorial number.
 * @author Georg Fischer
 */
public class A057706 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A057706() {
    super(1, new A088256(), k -> k.subtract(1));
  }
}
