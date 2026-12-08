package irvine.oeis.a402;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a400.A400039;

/**
 * A402944 allocated for Michael De Vlieger.
 * @author Sean A. Irvine
 */
public class A402944 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A402944() {
    super(1, new A400039(), new A402943());
  }
}
