package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A366520 Largest odd divisor of n which is &lt; sqrt(n), for n &gt;= 2; a(1) = 1.
 * @author Gregory Morse
 */
public class A366520 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A366520() {
    super(1, Z.ONE, Z::max, (n, d) -> d.square().compareTo(n) < 0 && d.isOdd() ? d : Z.ONE);
  }
}
