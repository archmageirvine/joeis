package irvine.oeis.a278;

import irvine.oeis.a131.A131205;
import irvine.oeis.a277.A277903;

/**
 * A278163 a(n) = the least k such that A131205(1+k) &gt;= n; each n occurs A000123(n) times.
 * @author Gregory Morse
 */
public class A278163 extends A277903 {

  /** Construct the sequence. */
  public A278163() {
    super(new A131205());
  }
}
