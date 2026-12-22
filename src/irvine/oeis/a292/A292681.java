package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ca.BinaryIntegerAutomaton;

/**
 * A292681 Rule 6: (000, ..., 111) -&gt; (0, 1, 1, 0, 0, 0, 0, 0), without extending to the right of input bit 0.
 * @author Gregory Morse
 */
public class A292681 extends LambdaSequence {

  /** Construct the sequence. */
  public A292681() {
    super(0, n -> BinaryIntegerAutomaton.local(Z.valueOf(n).shiftLeft(1), 3, Z.valueOf(6)));
  }
}
