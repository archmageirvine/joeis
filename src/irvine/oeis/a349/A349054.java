package irvine.oeis.a349;

import irvine.oeis.a129.A129838;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A349054 Number of alternating strict compositions of n. Number of alternating (up/down or down/up) permutations of strict integer partitions of n.
 * @author Gregory Morse
 */
public class A349054 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A349054() {
    super(0, new A129838(), k -> k.multiply(2).subtract(1));
  }
}
