package irvine.oeis.a336;

import irvine.oeis.FilterSequence;
import irvine.oeis.a096.A096234;
import irvine.oeis.a220.A220570;

/**
 * A336144 Integers that are Colombian and not Brazilian.
 * @author Gregory Morse
 */
public class A336144 extends FilterSequence {

  /** Construct the sequence. */
  public A336144() {
    super(1, new A220570(), t -> A096234.generator(t.longValueExact()) < 0);
  }
}
