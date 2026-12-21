package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ca.BinaryIntegerAutomaton;

/**
 * A292680 Rule 6: 000, ..., 111 -&gt; 0, 1, 1, 0, 0, 0, 0, 0.
 * @author Gregory Morse
 */
public class A292680 extends LambdaSequence {

  /** Construct the sequence. */
  public A292680() {
    super(0, n -> BinaryIntegerAutomaton.local(Z.valueOf(n).shiftLeft(2), 3, Z.valueOf(6)));
  }
}
