package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A290309 Number of units u in Z/nZ such that Phi(5,u) is a unit, where Phi is the cyclotomic polynomial.
 * @author Gregory Morse
 */
public class A290309 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A290309() {
    super(1, (p, e) -> {
      // Exclude the four primitive fifth roots, or the single root 1 in characteristic 5.
      final int roots = Z.FIVE.equals(p) ? 1 : p.mod(5) == 1 ? 4 : 0;
      return p.pow(e - 1).multiply(p.subtract(1 + roots));
    });
  }
}
