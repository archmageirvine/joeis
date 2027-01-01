package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006753;

/**
 * A357841 Smith numbers (A006753) for which the arithmetic derivative (A003415) is also a Smith number.
 * @author Gregory Morse
 */
public class A357841 extends FilterSequence {

  /** Construct the sequence. */
  public A357841() {
    super(1, new A006753(), n -> Predicates.SMITH.is(Functions.ARD.z(n)));
  }
}
