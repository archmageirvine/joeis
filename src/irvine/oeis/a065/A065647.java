package irvine.oeis.a065;

import irvine.oeis.a005.A005597;
import irvine.oeis.cons.CertifiedConvergentSequence;

/**
 * A065647 Numerators of convergents to twin prime constant.
 * @author Gregory Morse
 */
public class A065647 extends CertifiedConvergentSequence {

  /** Construct the sequence. */
  public A065647() {
    super(0, new A005597().getCR(), true);
  }
}
