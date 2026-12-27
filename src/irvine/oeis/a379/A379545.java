package irvine.oeis.a379;

import irvine.oeis.triangle.DivisorCompanionRows;
import irvine.oeis.triangle.DivisorRows;

/**
 * A379545 Triangle read by rows where row n lists powerful divisors d | n (i.e., d in A001694).
 * @author Gregory Morse
 */
public class A379545 extends DivisorRows {

  /** Construct the sequence. */
  public A379545() {
    super(1, 1, n -> filter(divisors(n), d -> DivisorCompanionRows.powerful(d)));
  }
}
