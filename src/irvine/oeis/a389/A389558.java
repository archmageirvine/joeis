package irvine.oeis.a389;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A389558 Powerful numbers that are neither cubefull nor powers of squarefree numbers.
 * @author Gregory Morse
 */
public class A389558 extends FilterSequence {

  /** Construct the sequence. */
  public A389558() {
    super(1, new A001694(), n -> Jaguar.factor(n).minExponent() == 2 && PowerfulNumberUtils.nonuniformExponents(n));
  }
}
