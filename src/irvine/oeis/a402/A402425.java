package irvine.oeis.a402;

import irvine.oeis.a031.A031883;

/**
 * A402425 Smallest k such that the k-th and all later rows of the triangle of iterated absolute differences of the first n differences between lucky numbers contain no entries exceeding 2 (the row of the gaps itself is row 0).
 * @author Sean A. Irvine
 */
public class A402425 extends A402424 {

  /** Construct the sequence. */
  public A402425() {
    super(new A031883());
  }
}
