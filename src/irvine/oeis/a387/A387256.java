package irvine.oeis.a387;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a286.A286708;

/**
 * A387256 Powerful numbers that are neither cubefull nor prime powers.
 * @author Gregory Morse
 */
public class A387256 extends FilterSequence {

  /** Construct the sequence. */
  public A387256() {
    super(1, new A286708(), n -> Jaguar.factor(n).minExponent() == 2);
  }
}
