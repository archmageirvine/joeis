package irvine.oeis.a269;

import irvine.oeis.a250.A250469;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A269360 Permutation of even numbers: a(n) = 1 + A250469(n).
 * @author Gregory Morse
 */
public class A269360 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A269360() {
    super(1, new A250469(), n -> n.add(1));
  }
}
