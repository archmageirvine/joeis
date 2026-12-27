package irvine.oeis.a374;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a096.A096234;

/**
 * A374101 Numbers k such that k and k+2 are both self numbers (A003052).
 * @author Gregory Morse
 */
public class A374101 extends FilterSequence {

  /** Construct the sequence. */
  public A374101() {
    super(1, new A000027(), t -> A096234.generator(t.longValueExact()) < 0 && A096234.generator(t.add(2).longValueExact()) < 0);
  }
}
