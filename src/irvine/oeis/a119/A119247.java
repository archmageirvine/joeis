package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A119247 Numbers not containing their digital root in decimal representation.
 * @author Gregory Morse
 */
public class A119247 extends FilterSequence {

  /** Construct the sequence. */
  public A119247() {
    super(1, new A001477(), n -> !n.toString().contains(Functions.DIGIT_SUM_ROOT.z(n).toString()));
  }
}
