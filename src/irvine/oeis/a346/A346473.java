package irvine.oeis.a346;

import irvine.oeis.a280.A280692;
import irvine.oeis.a286.A286385;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A346473 a(n) = A250469(n) - sigma(n).
 * @author Gregory Morse
 */
public class A346473 extends PairTransformSequence {

  /** Construct the sequence. */
  public A346473() {
    super(1, new A286385(), new A280692(), (n, u, v) -> u.subtract(v));
  }
}
