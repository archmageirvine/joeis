package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ca.BinaryIntegerAutomaton;

/**
 * A356215 The binary expansion of a(n) is obtained by applying the elementary cellular automaton with rule (2*n) mod 16 to the binary expansion of n.
 * mod 16 to the binary expansion of n.
 * @author Gregory Morse
 */
public class A356215 extends LambdaSequence {

  /** Construct the sequence. */
  public A356215() {
    super(0, n -> BinaryIntegerAutomaton.local(Z.valueOf(n), 2, Z.valueOf(n).multiply2()));
  }
}
