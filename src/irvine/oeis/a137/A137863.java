package irvine.oeis.a137;

import irvine.oeis.DistinctSequence;
import irvine.oeis.a109.A109379;

/**
 * A137863 Orders of simple groups which are non-cyclic and non-alternating.
 * @author Gregory Morse
 */
public class A137863 extends DistinctSequence {

  /** Construct the sequence. */
  public A137863() {
    super(1, new A109379(false, true));
  }
}
