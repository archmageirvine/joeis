package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a133.A133364;

/**
 * A286302 Numbers n such that A133364(n) &lt;= 1.
 * @author Gregory Morse
 */
public class A286302 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A286302() {
    super(1, 1, new A133364(), v -> v.compareTo(Z.ONE) <= 0);
  }
}
