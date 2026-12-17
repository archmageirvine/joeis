package irvine.oeis.a006;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A006709 Expansion of a modular function.
 * @author Sean A. Irvine
 */
public class A006709 extends EtaProductSequence {

  /** Construct the sequence. */
  public A006709() {
    super(-2, "[1,2;2,2;3,10;6,-14]");
  }
}
