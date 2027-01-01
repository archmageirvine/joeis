package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A366523 Largest square divisor of n which is &lt;= sqrt(n).
 * @author Gregory Morse
 */
public class A366523 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A366523() {
    super(1, Z.ONE, Z::max, (n, d) -> d.square().compareTo(n) <= 0 && d.isSquare() ? d : Z.ONE);
  }
}
