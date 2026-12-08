package irvine.oeis.a347;

import irvine.oeis.a250.A250469;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A347378 a(n) = A250469(n) - n.
 * @author Gregory Morse
 */
public class A347378 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A347378() {
    super(1, new A250469(), (n, v) -> v.subtract(n));
  }
}
