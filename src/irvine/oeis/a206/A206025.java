package irvine.oeis.a206;

import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A206025
 * @author Gregory Morse
 */
public class A206025 extends FilterSequence {

  /** Construct the sequence. */
  public A206025() {
    super(1, new A000217(), n -> !n.isZero() && DivisorSetPartitions.layers(n.longValueExact(), 3));
  }
}
