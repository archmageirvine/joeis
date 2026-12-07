package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A087687 Number of solutions to x^2 + y^2 + z^2 == 0 (mod n).
 * @author Sean A. Irvine
 */
public class A087687 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A087687() {
    super(1, (p, e) -> p.equals(Z.TWO)
      ? Z.TWO.pow(e + (e + 1) / 2)
      : p.pow(e + (e - 1) / 2).multiply(p.pow(e / 2).multiply(p.add(1)).subtract(1)));
  }
}
