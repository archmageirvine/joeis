package irvine.oeis.a198;

import irvine.oeis.recur.MatulaSubtreeIndices;

/**
 * A198340 The overall Wiener index of the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A198340 extends MatulaSubtreeIndices {

  /** Construct the sequence. */
  public A198340() {
    super(Index.WIENER);
  }
}
