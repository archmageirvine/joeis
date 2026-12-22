package irvine.oeis.a344;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a080.A080193;

/**
 * A344294 5-smooth but not 3-smooth numbers k such that A056239(k) &gt;= 2*A001222(k).
 * @author Gregory Morse
 */
public class A344294 extends IntersectionSequence {

  /** Construct the sequence. */
  public A344294() {
    super(1, new A080193(), new A344291());
  }
}
