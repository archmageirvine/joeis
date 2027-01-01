package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a297.A297112;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A324195 Cumulative bitwise-OR of A297112(d), where d ranges over the divisors d of n.
 * @author Gregory Morse
 */
public class A324195 extends DivisorFoldSequence {

  private A324195(final DirectSequence s) {
    super(1, Z.ZERO, Z::or, (n, d) -> s.a(d));
  }

  /** Construct the sequence. */
  public A324195() {
    this(DirectSequence.create(1, new A297112()));
  }
}
