package irvine.oeis.a402;

import irvine.oeis.InverseSequence;
import irvine.oeis.a398.A398764;

/**
 * A402510 First occurrence of n in A398764.
 * @author Sean A. Irvine
 */
public class A402510 extends InverseSequence {

  /** Construct the sequence. */
  public A402510() {
    super(0, 0, new A398764());
  }
}
