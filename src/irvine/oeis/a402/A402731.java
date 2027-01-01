package irvine.oeis.a402;

import irvine.oeis.InverseSequence;
import irvine.oeis.a403.A403867;

/**
 * A402731 Inverse of A403867, or 0 if n does not occur in A403867.
 * @author Sean A. Irvine
 */
public class A402731 extends InverseSequence {

  /** Construct the sequence. */
  public A402731() {
    super(1, new A403867());
  }
}
