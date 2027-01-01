package irvine.oeis.a278;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A278931 Semiprimes whose ternary representations are also semiprime when read as a decimal number.
 * @author Gregory Morse
 */
public class A278931 extends FilterSequence {

  /** Construct the sequence. */
  public A278931() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(new Z(n.toString(3))));
  }
}
