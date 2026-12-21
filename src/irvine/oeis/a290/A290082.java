package irvine.oeis.a290;

import irvine.oeis.a003.A003961;
import irvine.oeis.transform.UnitGroupLabels;

/**
 * A290082 Restricted growth sequence transform of A289625(A003961(n)).
 * @author Gregory Morse
 */
public class A290082 extends UnitGroupLabels {

  /** Construct the sequence. */
  public A290082() {
    super(1, new A003961(), false);
  }
}
