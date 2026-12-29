package irvine.oeis.a088;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A088011 Even and odd solutions to abs(sigma(x)-2x) &lt;= log(x). Numbers n whose abundance-radius does not exceed log(n).
 * @author Sean A. Irvine
 */
public class A088011 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A088011() {
    super(1, k -> Functions.SIGMA1.z(k).subtract(2 * k).abs().compareTo(CR.valueOf(k).log().floor()) <= 0);
  }
}

