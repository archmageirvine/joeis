package irvine.oeis.a088;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A088012 Odd solutions to abs(sigma(k) - 2k) &lt;= log(k). Numbers k whose abundance-radius does not exceed log(k).
 * @author Sean A. Irvine
 */
public class A088012 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A088012() {
    super(1, 1155, 2, k -> Functions.SIGMA1.z(k).subtract(2 * k).abs().compareTo(CR.valueOf(k).log().floor()) <= 0);
  }
}

