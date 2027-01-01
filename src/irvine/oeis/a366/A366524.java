package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A366524 Largest square divisor of n which is &lt; sqrt(n), for n &gt;= 2; a(1) = 1.
 * @author Gregory Morse
 */
public class A366524 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A366524() {
    super(1, Z.ONE, Z::max, (n, d) -> d.square().compareTo(n) < 0 && d.isSquare() ? d : Z.ONE);
  }
}
