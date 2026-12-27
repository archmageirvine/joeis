package irvine.oeis.a336;

import irvine.oeis.FilterSequence;
import irvine.oeis.a096.A096234;
import irvine.oeis.a220.A220570;

/**
 * A336307 Numbers that are neither Colombian nor Brazilian.
 * @author Gregory Morse
 */
public class A336307 extends FilterSequence {

  /** Construct the sequence. */
  public A336307() {
    super(1, new A220570(), t -> A096234.generator(t.longValueExact()) >= 0);
  }
}
