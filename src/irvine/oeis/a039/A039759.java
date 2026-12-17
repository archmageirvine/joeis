package irvine.oeis.a039;

import irvine.oeis.gf.EgfSequence;

/**
 * A039759 Number of edges in the Hasse diagrams for the B-analogs of the partition lattices.
 * @author Sean A. Irvine
 */
public class A039759 extends EgfSequence {

  /** Construct the sequence. */
  public A039759() {
    super(0, "1/4*(exp(4*x)-1)*exp(1/2*exp(2*x)+x-1/2)");
  }
}
