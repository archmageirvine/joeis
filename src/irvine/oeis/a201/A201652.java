package irvine.oeis.a201;

import irvine.oeis.a085.A085623;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A201652 A085623(n)/2.
 * @author Gregory Morse
 */
public class A201652 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A201652() {
    super(2, new A085623(), k -> k.divide2());
  }
}
