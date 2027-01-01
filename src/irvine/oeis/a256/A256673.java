package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A256673 Odd numbers with prime arithmetic derivative A003415.
 * @author Gregory Morse
 */
public class A256673 extends FilterSequence {

  /** Construct the sequence. */
  public A256673() {
    super(1, new A005408(), n -> Predicates.PRIME.is(Functions.ARD.z(n)));
  }
}
