package irvine.oeis.a195;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A195378 Numbers n such that n-th Fibonacci number has all digits 0 to 9.
 * @author Gregory Morse
 */
public class A195378 extends FilterSequence {

  /** Construct the sequence. */
  public A195378() {
    super(1, new A000027(), k -> Predicates.PANDIGITAL.is(Functions.FIBONACCI.z(k)));
  }
}
