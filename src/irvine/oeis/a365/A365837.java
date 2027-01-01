package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A365837 Largest proper square divisor of n, for n &gt;= 2; a(1) = 1.
 * @author Gregory Morse
 */
public class A365837 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A365837() {
    super(1, Z.ONE, Z::max, (n, d) -> !d.equals(n) && d.isSquare() ? d : Z.ONE);
  }
}
