package irvine.oeis.a235;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.base.DigitEdits;

/**
 * A235689 Semiprimes which remain semiprimes when the leftmost and rightmost digits are removed.
 * @author Gregory Morse
 */
public class A235689 extends FilterSequence {

  /** Construct the sequence. */
  public A235689() {
    super(1, new A001358(), p -> p.toString().length() > 2 && Jaguar.factorUpToSemiprime(DigitEdits.number(p.toString().substring(1, p.toString().length() - 1))).isSemiprime());
  }
}
