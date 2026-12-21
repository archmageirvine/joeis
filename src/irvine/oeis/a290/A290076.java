package irvine.oeis.a290;

import irvine.oeis.a005.A005940;
import irvine.oeis.transform.UnitGroupLabels;

/**
 * A290076 Restricted growth sequence transform of A289625(A005940(1+n)).
 * @author Gregory Morse
 */
public class A290076 extends UnitGroupLabels {

  /** Construct the sequence. */
  public A290076() {
    super(0, new A005940(), false);
  }
}
