package irvine.oeis.a403;

import irvine.oeis.InverseSequence;
import irvine.oeis.a402.A402410;

/**
 * A403724 Inverse of A402410, or 0 if n does not occur in A402410.
 * @author Sean A. Irvine
 */
public class A403724 extends InverseSequence {

  /** Construct the sequence. */
  public A403724() {
    super(1, new A402410());
  }
}
