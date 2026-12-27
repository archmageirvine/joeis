package irvine.oeis.a143;

import irvine.oeis.a351.A351599;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A143146 a(n) is the smallest positive multiple of n that has the same number of 0's as 1's in its binary representation.
 * @author Gregory Morse
 */
public class A143146 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A143146() {
    super(1, new A351599(), (n, k) -> k.multiply(n));
  }
}
