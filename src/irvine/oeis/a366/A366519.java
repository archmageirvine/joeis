package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A366519 Largest odd divisor of n which is &lt;= sqrt(n).
 * @author Gregory Morse
 */
public class A366519 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A366519() {
    super(1, Z.ONE, Z::max, (n, d) -> d.square().compareTo(n) <= 0 && d.isOdd() ? d : Z.ONE);
  }
}
