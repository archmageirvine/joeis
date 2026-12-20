package irvine.oeis.a004;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A004531 Number of integer solutions to x^2 + 4 * y^2 = n.
 * @author Sean A. Irvine
 */
public class A004531 extends EtaProductSequence {

  /** Construct the sequence. */
  public A004531() {
    super(0, "[1,-2;2,5;4,-4;8,5;16,-2]");
  }
}
