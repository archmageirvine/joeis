package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a056.A056040;

/**
 * A196750 Numbers k such that 3, 5, 7 and 11 do not divide swing(k) = A056040(k).
 * @author Georg Fischer
 */
public class A196750 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A196750() {
    super(1, 0, new A056040(), t -> t.gcd(Z.valueOf(3 * 5 * 7 * 11)).isOne());
  }
}
