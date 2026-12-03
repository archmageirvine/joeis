package irvine.oeis.a301;

import irvine.oeis.transform.FactorialBaseRows;

/**
 * A301652 Triangle read by rows: row n gives the digits of n in factorial base in reversed order.
 * @author Gregory Morse
 */
public class A301652 extends FactorialBaseRows {

  /** Construct the sequence. */
  public A301652() {
    super(0, true);
  }
}
