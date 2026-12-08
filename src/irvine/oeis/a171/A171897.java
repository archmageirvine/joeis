package irvine.oeis.a171;

import irvine.oeis.DistinctSequence;
import irvine.oeis.a181.A181391;

/**
 * A171897 Numbers in the van Eck sequence A181391 in order of first appearance.
 * @author Gregory Morse
 */
public class A171897 extends DistinctSequence {

  /** Construct the sequence. */
  public A171897() {
    super(1, new A181391());
  }
}
