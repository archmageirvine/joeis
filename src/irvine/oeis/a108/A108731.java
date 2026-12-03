package irvine.oeis.a108;

import irvine.oeis.transform.FactorialBaseRows;

/**
 * A108731 Triangle read by rows: row n gives digits of n in factorial base.
 * @author Gregory Morse
 */
public class A108731 extends FactorialBaseRows {

  /** Construct the sequence. */
  public A108731() {
    super(0, false);
  }
}
