package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A382053 Numbers k such that Fibonacci(k) has a Fibonacci number of 1's in its binary representation.
 * @author Gregory Morse
 */
public class A382053 extends FilterSequence {

  /** Construct the sequence. */
  public A382053() {
    super(1, new A001477(), k -> Predicates.FIBONACCI.is(Functions.FIBONACCI.z(k).bitCount()));
  }
}
