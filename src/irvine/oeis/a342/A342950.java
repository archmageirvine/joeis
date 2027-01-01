package irvine.oeis.a342;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002473;

/**
 * A342950 7-smooth numbers not divisible by 10: positive numbers whose prime divisors are all &lt;= 7 but do not contain both 2 and 5.
 * @author Gregory Morse
 */
public class A342950 extends FilterSequence {

  /** Construct the sequence. */
  public A342950() {
    super(1, new A002473(), n -> n.mod(10) != 0);
  }
}
