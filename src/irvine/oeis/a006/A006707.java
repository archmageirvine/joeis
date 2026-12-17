package irvine.oeis.a006;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A006707 Expansion of a modular function.
 * @author Sean A. Irvine
 */
public class A006707 extends EtaProductSequence {

  /** Construct the sequence. */
  public A006707() {
    super(-2, "[1,-7;2,11;3,13;6,-17]");
  }
}
