package irvine.oeis.a238;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A238605 Semiprimes n such that (n+1)/4 also is a semiprime.
 * @author Gregory Morse
 */
public class A238605 extends FilterSequence {

  /** Construct the sequence. */
  public A238605() {
    super(1, new A001358(), n -> n.mod(4) == 3 && Predicates.SEMIPRIME.is(n.add(1).divide(4)));
  }
}
