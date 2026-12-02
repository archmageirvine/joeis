package irvine.oeis.a262;

import irvine.oeis.Conjectural;
import irvine.oeis.gf.GfSequence;

/**
 * A262115 Irregular triangle read by rows: row b (b &gt;= 2) gives periodic part of digits of the base-b expansion of 1/7.
 * @author Sean A. Irvine
 */
public class A262115 extends GfSequence implements Conjectural {

  /** Construct the sequence. */
  public A262115() {
    super(2, "x^4*(x^39 +x^38 +x^37 +x^36 +2*x^35 +2*x^34 +2*x^33 +x^32 +x^31 +2*x^30 +x^29 +3*x^28 +3*x^27 +4*x^26 +2*x^25 +2*x^24 +x^23 +3*x^22 +2*x^21 +x^20 +x^19 +x^18 +5*x^17 +2*x^15 +x^14 +4*x^13 +2*x^12 +3*x^11 +x^9 +2*x^8 +2*x^6 +x^5 +2*x^4 +x^2 +1) / (x^44 -2*x^22 +1)");
  }
}
