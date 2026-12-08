package irvine.oeis.a161;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161208 a(n) = (A161206(n+1)-1)/2.
 * @author Gregory Morse
 */
public class A161208 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161208() {
    super(0, new A161206().skip(1), v -> v.subtract(1).divide2());
  }
}
