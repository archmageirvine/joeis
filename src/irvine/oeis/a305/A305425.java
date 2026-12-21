package irvine.oeis.a305;

import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305425 a(n) = n/2 for even n, a(n) = A305422(n) for odd n.
 * @author Gregory Morse
 */
public class A305425 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A305425() {
    super(1, new A000027(), k -> k.isEven() ? k.divide2() : A305422.down(k));
  }
}
