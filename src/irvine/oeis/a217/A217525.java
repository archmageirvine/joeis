package irvine.oeis.a217;

import irvine.oeis.gf.GfSequence;

/**
 * A217525 From the enumeration of involutions avoiding the pattern 4321.
 * @author Gregory Morse
 */
public class A217525 extends GfSequence {

  /** Construct the sequence. */
  public A217525() {
    super(0, "((1/2)*(((((0 - 2)*(x + 1))*(x^(2))) - sqrt((((4/((x^(2)) + 1)) + (1/((x + 1)^(2)))) - 4))) + (1/(x + 1))))");
  }
}
