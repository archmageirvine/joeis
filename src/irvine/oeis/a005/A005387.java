package irvine.oeis.a005;

import irvine.oeis.gf.EgfSequence;

/**
 * A005387 Number of partitional matroids on n elements.
 * @author Sean A. Irvine
 */
public class A005387 extends EgfSequence {

  /** Construct the sequence. */
  public A005387() {
    super(0, "exp((x-1)*exp(x)+2*x+1)");
  }
}
