package irvine.oeis.a378;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A378629 Powerful numbers k such that both k-1 and k+1 are in A126706.
 * @author Gregory Morse
 */
public class A378629 extends FilterSequence {

  /** Construct the sequence. */
  public A378629() {
    super(1, new A001694().skip(1), n -> !Predicates.SQUARE_FREE.is(n.subtract(1)) && !Predicates.PRIME_POWER.is(n.subtract(1))
      && !Predicates.SQUARE_FREE.is(n.add(1)) && !Predicates.PRIME_POWER.is(n.add(1)));
  }
}
