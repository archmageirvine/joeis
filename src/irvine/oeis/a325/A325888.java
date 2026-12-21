package irvine.oeis.a325;

import irvine.oeis.a321.A321296;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A325888 Number of colored set partitions of [n] where colors of the elements of subsets are in (weakly) increasing order and all colors of an initial interval of the color palette are used.
 * @author Gregory Morse
 */
public class A325888 extends RowSumSequence {

  /** Construct the sequence. */
  public A325888() {
    super(0, new A321296());
  }
}
