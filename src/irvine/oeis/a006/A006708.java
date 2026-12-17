package irvine.oeis.a006;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A006708 Expansion of a modular function for gamma_0(6).
 * @author Sean A. Irvine
 */
public class A006708 extends EtaProductSequence {

  /** Construct the sequence. */
  public A006708() {
    super(-2, "[1,1;2,7;3,5;6,-13]");
  }
}
