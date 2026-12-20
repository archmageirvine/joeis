package irvine.oeis.a045;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A045828 One fourth of theta series of cubic lattice with respect to face.
 * @author Sean A. Irvine
 */
public class A045828 extends EtaProductSequence {

  /** Construct the sequence. */
  public A045828() {
    super(0, "[1,-2;2,3;4,2]");
  }
}
