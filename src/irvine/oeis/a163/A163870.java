package irvine.oeis.a163;

import irvine.oeis.a002.A002808;
import irvine.oeis.triangle.DivisorRows;

/**
 * A163870 Triangle read by rows: row n lists the nontrivial divisors of the n-th composite.
 * @author Gregory Morse
 */
public class A163870 extends DivisorRows {

  /** Construct the sequence. */
  public A163870() {
    super(1, new A002808(), n -> interior(divisors(n), false));
  }
}
