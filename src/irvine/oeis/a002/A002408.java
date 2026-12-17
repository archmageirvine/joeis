package irvine.oeis.a002;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A002408 Expansion of 8-dimensional cusp form.
 * @author Sean A. Irvine
 */
public class A002408 extends EtaProductSequence {

  /** Construct the sequence. */
  public A002408() {
    super(0, "[1,8;2,-8;4,8]", "0");
  }
}
