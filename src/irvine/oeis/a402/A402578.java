package irvine.oeis.a402;

import irvine.oeis.a052.A052128;
import irvine.oeis.a345.A345994;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A402578 a(n) = A052128(n) - A345994(n).
 * @author Gregory Morse
 */
public class A402578 extends PairTransformSequence {

  /** Construct the sequence. */
  public A402578() {
    super(1, new A052128(), new A345994(), (n, u, v) -> u.subtract(v));
  }
}
