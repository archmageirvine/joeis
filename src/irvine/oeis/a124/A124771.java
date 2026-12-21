package irvine.oeis.a124;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A124771 Number of distinct subsequences for compositions in standard order.
 * @author Gregory Morse
 */
public class A124771 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A124771() {
    super(0, new A124770(), k -> k.add(1));
  }
}
