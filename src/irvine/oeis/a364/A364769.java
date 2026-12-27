package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005153;

/**
 * A364769 Numbers k for which k and the arithmetic derivative k' (A003415) are practical numbers (A005153).
 * @author Gregory Morse
 */
public class A364769 extends FilterSequence {

  /** Construct the sequence. */
  public A364769() {
    super(1, new A005153().skip(1), k -> Predicates.PRACTICAL.is(Functions.ARD.z(k)));
  }
}
