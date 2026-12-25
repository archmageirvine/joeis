package irvine.oeis.a341;

import irvine.oeis.a000.A000556;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A341726 Column 1 of A341723.
 * @author Gregory Morse
 */
public class A341726 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A341726() {
    super(1, new A000556(), (n, v) -> v.multiply((n & 1) == 1 ? n : -n));
  }
}
