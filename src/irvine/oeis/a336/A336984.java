package irvine.oeis.a336;

import irvine.oeis.FilterSequence;
import irvine.oeis.a096.A096234;

/**
 * A336984 Colombian numbers that are also Bogot\u00e1 numbers.
 * @author Gregory Morse
 */
public class A336984 extends FilterSequence {

  /** Construct the sequence. */
  public A336984() {
    super(1, new A336826().skip(1), t -> A096234.generator(t.longValueExact()) < 0);
  }
}
