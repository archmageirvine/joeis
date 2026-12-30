package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a280.A280998;

/**
 * A281014 Numbers with both prime number of 0's and prime number of 1's in their binary reflected Gray code representation.
 * @author Gregory Morse
 */
public class A281014 extends FilterSequence {

  /** Construct the sequence. */
  public A281014() {
    super(1, new A280998(), k -> Predicates.PRIME.is(k.bitLength() - Functions.GRAY_ENCODE.z(k).bitCount()));
  }
}
