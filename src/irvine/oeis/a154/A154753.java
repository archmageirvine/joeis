package irvine.oeis.a154;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a046.A046737;

/**
 * A154753 Reduced period of the Fibonacci 3-step sequence A000073 mod prime(n).
 * @author Gregory Morse
 */
public class A154753 extends FilterSequence {

  /** Construct the sequence. */
  public A154753() {
    super(1, new A046737(), (k, v) -> Predicates.PRIME.is(k));
  }
}
