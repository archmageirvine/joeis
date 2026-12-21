package irvine.oeis.a382;

import irvine.oeis.CompositionParts;
import irvine.oeis.a000.A000142;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A382774 Number of ways to permute the prime indices of n! so that the run-lengths are all different.
 * @author Gregory Morse
 */
public class A382774 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A382774() {
    super(0, new A000142(), f -> A382771.distinct(CompositionParts.primeExponents(f)));
  }
}
