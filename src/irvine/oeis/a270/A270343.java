package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A270343 Numbers k that end with ( sum of digits of k )^2.
 * @author Gregory Morse
 */
public class A270343 extends FilterSequence {

  /** Construct the sequence. */
  public A270343() {
    super(1, new A001477(), n -> n.toString().endsWith(Functions.DIGIT_SUM.z(n).square().toString()));
  }
}
