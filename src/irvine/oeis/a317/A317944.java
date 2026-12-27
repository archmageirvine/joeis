package irvine.oeis.a317;

import irvine.oeis.a286.A286378;
import irvine.oeis.a319.A319342;

/**
 * A317944 a(n) = Product_{d|n, d&gt;1} prime(A286378(d)-1).
 * @author Gregory Morse
 */
public class A317944 extends A319342 {

  /** Construct the sequence. */
  public A317944() {
    super(new A286378().skip(), 1, false, false);
  }
}
