package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A395438 Largest divisor of n not exceeding 1 + sqrt(1 + 8*n)/2.
 * @author Gregory Morse
 */
public class A395438 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A395438() {
    super(1, Z.ONE, Z::max, (n, d) -> d.multiply(d.subtract(1)).compareTo(n.multiply2()) <= 0 ? d : Z.ONE);
  }
}
