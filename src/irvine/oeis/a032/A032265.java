package irvine.oeis.a032;

import irvine.oeis.gf.EgfSequence;

/**
 * A032265 Number of ways to partition n labeled elements into pie slices of at least 2 elements allowing the pie to be turned over.
 * @author Sean A. Irvine
 */
public class A032265 extends EgfSequence {

  /** Construct the sequence. */
  public A032265() {
    super(0, "1+((exp(x)-1-x)+(exp(x)-1-x)^2/2-log(2+x-exp(x)))/2");
  }
}
