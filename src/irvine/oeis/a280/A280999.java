package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A280999 Numbers with a prime number of 0's in their binary reflected Gray code representation.
 * @author Gregory Morse
 */
public class A280999 extends FilterSequence {

  /** Construct the sequence. */
  public A280999() {
    super(1, new A000027(), k -> Predicates.PRIME.is(k.bitLength() - Functions.GRAY_ENCODE.z(k).bitCount()));
  }
}
