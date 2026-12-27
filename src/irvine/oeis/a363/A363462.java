package irvine.oeis.a363;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003415;

/**
 * A363462 Numbers k for which the arithmetic derivative k' (A003415) is a Fibonacci number (A000045).
 * @author Gregory Morse
 */
public class A363462 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A363462() {
    super(1, new A003415().skip(1), Predicates.FIBONACCI::is);
  }
}
