package irvine.oeis.a304;

import irvine.oeis.a301.A301855;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304795 Number of positive special sums of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A304795 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304795() {
    super(1, new A301855(), n -> n.subtract(1));
  }
}
