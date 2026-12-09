package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ca.BinaryIntegerAutomaton;

/**
 * A352528 The binary expansion of a(n) is obtained by applying the elementary cellular automaton with rule (2*n) mod 256 to the binary expansion of n.
 * mod 256 to the binary expansion of n.
 * @author Gregory Morse
 */
public class A352528 extends LambdaSequence {

  /** Construct the sequence. */
  public A352528() {
    super(0, n -> BinaryIntegerAutomaton.local(Z.valueOf(n), 3, Z.valueOf(n).multiply2()));
  }
}
