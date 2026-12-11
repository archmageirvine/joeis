package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.a179.A179043;
import irvine.oeis.a184.A184272;
import irvine.oeis.a184.A184278;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A376824 Number of colorings of a toroidal n X n grid using exactly four colors under translational symmetry.
 * @author Gregory Morse
 */
public class A376824 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A376824() {
    super(1, (n, s) -> s[1].a(n).subtract(Z.valueOf(4).multiply(s[2].a(n))).add(Z.valueOf(6).multiply(s[0].a(n))).subtract(4),
      source(0, new A179043()), source(1, new A184272()), source(1, new A184278()));
  }
}
