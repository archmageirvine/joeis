package irvine.oeis.a045;

import irvine.oeis.a004.A004034;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A045824 a(n) = A004034(n)/16.
 * @author Gregory Morse
 */
public class A045824 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A045824() {
    super(0, new A004034(), k -> k.divide(16));
  }
}
