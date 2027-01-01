package irvine.oeis.a275;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A275902 Following the successive antidiagonals in A275895, let the n-th queen appear in square (x(n),y(n)); sequence gives y(n).
 * @author Gregory Morse
 */
public class A275902 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A275902() {
    super(0, new A275900(), v -> v.subtract(1));
  }
}
