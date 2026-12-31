package irvine.oeis.a275;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A275597 Number of simple labeled graphs G on n vertices such that for each k in {1,2,...,n}, G has exactly k connected components and the vertices labeled with {1,2,...,k} are all in different components.
 * @author Gregory Morse
 */
public class A275597 extends RowSumSequence {

  /** Construct the sequence. */
  public A275597() {
    super(1, new A275595());
  }
}
