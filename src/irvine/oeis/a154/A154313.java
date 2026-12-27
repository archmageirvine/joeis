package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a007.A007605;

/**
 * A154313 Numbers n such that abs(A007605(n) - A007953(n)) &lt; 2.
 * @author Gregory Morse
 */
public class A154313 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A154313() {
    super(1, 1, new A007605(), (n, t) -> Math.abs(Functions.DIGIT_SUM.i(n) - t.intValue()) < 2);
  }
}
