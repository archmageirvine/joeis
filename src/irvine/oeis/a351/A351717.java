package irvine.oeis.a351;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a130.A130311;

/**
 * A351717 Numbers whose maximal (or lazy) Lucas representation (A130311) is palindromic.
 * @author Gregory Morse
 */
public class A351717 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A351717() {
    super(1, 0, new A130311(), n -> Predicates.PALINDROME.is(n));
  }
}
