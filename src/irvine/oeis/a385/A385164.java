package irvine.oeis.a385;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A385164 Let p = A002145(n) be the n-th prime == 3 (mod 4); 8*a(n) is the multiplicative order of 1+-i modulo p in Gaussian integers.
 * @author Gregory Morse
 */
public class A385164 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A385164() {
    super(new A385163(), v -> v.divide(8));
  }
}
