package irvine.oeis.a376;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A376235 Prime numbers with Hamming weight neither prime nor a power of 2.
 * @author Gregory Morse
 */
public class A376235 extends FilterSequence {

  /** Construct the sequence. */
  public A376235() {
    super(1, new A000040(), n -> Integer.bitCount(n.bitCount()) != 1 && !Predicates.PRIME.is(n.bitCount()));
  }
}
