package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;

/**
 * A202581
 * @author Gregory Morse
 */
public class A202581 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A202581() {
    super(Rule.NONDECREASING, 3);
  }
}
