package irvine.oeis.a143;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A143179 a(n) = A143178(n)/n.
 * @author Gregory Morse
 */
public class A143179 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A143179() {
    super(1, new A143178(), (n, k) -> k.divide(n));
  }
}
