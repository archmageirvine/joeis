package irvine.oeis.a139;

import irvine.oeis.a000.A000396;
import irvine.oeis.triangle.DivisorRows;

/**
 * A139246 Triangle read by rows: row n lists the proper divisors of n-th perfect number A000396(n).
 * @author Gregory Morse
 */
public class A139246 extends DivisorRows {

  /** Construct the sequence. */
  public A139246() {
    super(1, new A000396(), n -> proper(divisors(n)));
  }
}
