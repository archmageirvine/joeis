package irvine.oeis.a139;

import irvine.oeis.a061.A061652;
import irvine.oeis.triangle.DivisorRows;

/**
 * A139248 Triangle read by rows: row n lists the proper divisors of n-th even superperfect number A061652(n).
 * @author Gregory Morse
 */
public class A139248 extends DivisorRows {

  /** Construct the sequence. */
  public A139248() {
    super(1, new A061652(), n -> proper(divisors(n)));
  }
}
