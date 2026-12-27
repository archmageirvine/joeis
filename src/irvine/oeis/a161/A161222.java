package irvine.oeis.a161;

import irvine.oeis.LambdaSequence;

/**
 * A161222 Consider necklaces with n beads, each of one of four colors (say C1, C2, C3, C4), where the n segments of cord between the beads are each colored red or green; a(n) is the number of different necklaces under the action of the dihedral group D_{2n}.
 * @author Gregory Morse
 */
public class A161222 extends LambdaSequence {

  /** Construct the sequence. */
  public A161222() {
    super(0, n -> A161221.necklaces(Math.toIntExact(n), 2));
  }
}
