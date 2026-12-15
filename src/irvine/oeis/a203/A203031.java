package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;

/**
 * A203031
 * @author Gregory Morse
 */
public class A203031 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A203031() {
    super(Rule.EQUAL_ROWS, 3);
  }
}
