package irvine.oeis.a032;

import irvine.oeis.gf.EgfSequence;

/**
 * A032181 Number of ways to partition n labeled elements into pie slices each of at least 2 elements.
 * @author Sean A. Irvine
 */
public class A032181 extends EgfSequence {

  /** Construct the sequence. */
  public A032181() {
    super(1, "-log(2+x-exp(x))");
  }
}
