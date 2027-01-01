package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.PairSumSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A307950 Primes that are the sum of two prime-indexed triangular numbers.
 * @author Gregory Morse
 */
public class A307950 extends FilterSequence {

  /** Construct the sequence. */
  public A307950() {
    super(1, new PairSumSequence(new SimpleTransformSequence(1, new A000040(), Functions.TRIANGULAR::z)), n -> n.isProbablePrime());
  }
}
