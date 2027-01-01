package irvine.oeis.a242;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A242677 Semiprimes whose binary representation, read in decimal, is also semiprime.
 * @author Gregory Morse
 */
public class A242677 extends FilterSequence {

  /** Construct the sequence. */
  public A242677() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(new Z(n.toString(2))));
  }
}
