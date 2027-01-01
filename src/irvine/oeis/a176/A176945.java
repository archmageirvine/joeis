package irvine.oeis.a176;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A176945 Semiprimes s such that r=(s^2+1)/2 is also a semiprime.
 * @author Gregory Morse
 */
public class A176945 extends FilterSequence {

  /** Construct the sequence. */
  public A176945() {
    super(1, new A001358(), n -> n.isOdd() && Predicates.SEMIPRIME.is(n.square().add(1).divide2()));
  }
}
