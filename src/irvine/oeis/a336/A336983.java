package irvine.oeis.a336;

import irvine.oeis.FilterSequence;
import irvine.oeis.a096.A096234;

/**
 * A336983 Bogota numbers that are not Colombian numbers.
 * @author Gregory Morse
 */
public class A336983 extends FilterSequence {

  /** Construct the sequence. */
  public A336983() {
    super(1, new A336826().skip(1), t -> A096234.generator(t.longValueExact()) >= 0);
  }
}
