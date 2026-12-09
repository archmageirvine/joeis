package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ca.BinaryIntegerAutomaton;

/**
 * A356195 The binary expansion of a(n) is obtained by applying the totalistic cellular automaton with rule 2*n to the binary expansion of n.
 * the binary expansion of n.
 * @author Gregory Morse
 */
public class A356195 extends LambdaSequence {

  /** Construct the sequence. */
  public A356195() {
    super(0, n -> BinaryIntegerAutomaton.suffixPopulation(Z.valueOf(n), Z.valueOf(n).multiply2()));
  }
}
