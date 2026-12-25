package irvine.oeis.a210;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A210479 Primes p with p-1 and p+1 both practical: "Sandwich of the first kind".
 * @author Gregory Morse
 */
public class A210479 extends FilterSequence {

  /** Construct the sequence. */
  public A210479() {
    super(1, new A000040(), k -> Predicates.PRACTICAL.is(k.subtract(1))
      && Predicates.PRACTICAL.is(k.add(1)));
  }
}
