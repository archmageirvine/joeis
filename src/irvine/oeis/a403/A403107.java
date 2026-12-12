package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403107 Number of length n words over the alphabet [3] such that any prefix satisfies c(1) &gt;= c(2), c(2) &gt;= c(3), and c(1) != c(3), where c(i) is the number of occurrences of the letter i.
 * @author Sean A. Irvine
 */
public class A403107 extends GfSequence {

  /** Construct the sequence. */
  public A403107() {
    super(0, "A001006(x)/A005789(x^3)");
  }
}
