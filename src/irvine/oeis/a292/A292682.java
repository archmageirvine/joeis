package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ca.BinaryIntegerAutomaton;

/**
 * A292682 Rule 230: (000, ..., 111) -&gt; (0, 1, 1, 0, 0, 1, 1, 1), without extending to the right of input bit 0.
 * @author Gregory Morse
 */
public class A292682 extends LambdaSequence {

  /** Construct the sequence. */
  public A292682() {
    super(0, n -> BinaryIntegerAutomaton.local(Z.valueOf(n).shiftLeft(1), 3, Z.valueOf(230)));
  }
}
