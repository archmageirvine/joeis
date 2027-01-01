package irvine.oeis.a275;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A275901 Following the successive antidiagonals in A275895, let the n-th queen appear in square (x(n),y(n)); sequence gives x(n).
 * @author Gregory Morse
 */
public class A275901 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A275901() {
    super(0, new A275899(), v -> v.subtract(1));
  }
}
