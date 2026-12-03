package irvine.oeis.a351;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;

/**
 * A351987 Numbers with factorial base expansion digits in nonincreasing order.
 * @author Gregory Morse
 */
public class A351987 extends FilterSequence {

  /** Construct the sequence. */
  public A351987() {
    super(1, new A001477(), n -> FactorialBaseDigits.sortDescending(n).equals(n));
  }
}
