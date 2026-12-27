package irvine.oeis.a317;

import irvine.oeis.a286.A286378;
import irvine.oeis.a319.A319342;

/**
 * A317942 a(n) = Product_{d|n, d&lt;n} prime(A286378(d)-1).
 * @author Gregory Morse
 */
public class A317942 extends A319342 {

  /** Construct the sequence. */
  public A317942() {
    super(new A286378().skip(), 1, true, true);
  }
}
