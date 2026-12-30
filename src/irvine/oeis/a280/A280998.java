package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A280998 Numbers with a prime number of 1's in their binary reflected Gray code representation.
 * @author Gregory Morse
 */
public class A280998 extends FilterSequence {

  /** Construct the sequence. */
  public A280998() {
    super(1, new A000027(), k -> Predicates.PRIME.is(Functions.GRAY_ENCODE.z(k).bitCount()));
  }
}
