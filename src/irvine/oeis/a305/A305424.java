package irvine.oeis.a305;

import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305424 Permutation of natural numbers: a(n) = A305422(2*n-1).
 * @author Gregory Morse
 */
public class A305424 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A305424() {
    super(1, new A000027(), k -> A305422.down(k.multiply2().subtract(1)));
  }
}
