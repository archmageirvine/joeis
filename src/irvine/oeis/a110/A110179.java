package irvine.oeis.a110;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A110179 Least k such that phi(n+k) = 2*phi(n), where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A110179 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A110179() {
    super(1, new A110192(), (n, k) -> k.subtract(n));
  }
}
