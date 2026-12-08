package irvine.oeis.a230;

import irvine.oeis.a220.A220500;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A230978 a(n) = (A220500(n) - 1)/2.
 * @author Gregory Morse
 */
public class A230978 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A230978() {
    super(1, new A220500().skip(1), v -> v.subtract(1).divide2());
  }
}
