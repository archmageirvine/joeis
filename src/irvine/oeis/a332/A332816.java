package irvine.oeis.a332;

import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A332816 a(n) = A156552(A332808(n)).
 * @author Gregory Morse
 */
public class A332816 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A332816() {
    super(1, new A332808(), DoudnaTree::rank);
  }
}
