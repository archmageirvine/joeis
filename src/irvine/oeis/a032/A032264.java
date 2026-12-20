package irvine.oeis.a032;

import irvine.oeis.gf.EgfSequence;

/**
 * A032264 Number of ways to partition n labeled elements into pie slices of odd sizes allowing the pie to be turned over.
 * @author Sean A. Irvine
 */
public class A032264 extends EgfSequence {

  /** Construct the sequence. */
  public A032264() {
    super(0, "1+(sinh(x)+sinh(x)^2/2-log(1-sinh(x)))/2");
  }
}
