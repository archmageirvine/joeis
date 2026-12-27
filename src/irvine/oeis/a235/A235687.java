package irvine.oeis.a235;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.base.DigitEdits;

/**
 * A235687 Semiprimes which remain semiprimes when the rightmost digit is removed.
 * @author Gregory Morse
 */
public class A235687 extends FilterSequence {

  /** Construct the sequence. */
  public A235687() {
    super(1, new A001358(), p -> p.toString().length() > 1 && Jaguar.factorUpToSemiprime(DigitEdits.number(p.toString().substring(0, p.toString().length() - 1))).isSemiprime());
  }
}
