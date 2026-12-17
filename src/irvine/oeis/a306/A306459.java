package irvine.oeis.a306;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A306459 Number of ways to write n as w^3 + C(x+2,3) + C(y+2,3) + C(z+2,3), where w,x,y,z are nonnegative integers with x &lt;= y &lt;= z, and C(m,k) denotes the binomial coefficient m!/(k!*(m-k)!).
 * @author Gregory Morse
 */
public class A306459 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A306459() {
    super(0, 3, k -> k.multiply(k.add(1)).multiply(k.add(2)).divide(6), k -> k.pow(3));
  }
}
