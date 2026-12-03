package irvine.oeis.a166;

import irvine.oeis.DirectSequence;
import irvine.oeis.a018.A018252;
import irvine.oeis.a074.A074206;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A166281 Number of ordered factorizations of the nonprimes (A018252).
 * @author Gregory Morse
 */
public class A166281 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A166281() {
    super(1, DirectSequence.create(new A074206()), new A018252());
  }
}
