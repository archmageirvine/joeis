package irvine.oeis.a353;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A353624 a(0) = 0, and for n &gt; 0, a(n) is the least multiple of n that can be added to n without carries in balanced ternary.
 * @author Gregory Morse
 */
public class A353624 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A353624() {
    super(0, new A353623(), (n, v) -> v.multiply(n));
  }
}
