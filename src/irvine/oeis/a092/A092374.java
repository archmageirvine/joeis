package irvine.oeis.a092;

import irvine.oeis.triangle.PascalLoopNumerator;

/**
 * A092374 The O(1) loop model on the square lattice is defined as follows: At every vertex the loop turns to the left or to the right with equal probability, unless the vertex has been visited before, in which case the loop leaves the vertex via the unused edge. Every vertex is visited twice. The probability that a face of the lattice on an n X infinity cylinder is surrounded by two loops is conjectured to be given by a(n)/A_{HT}(n)^2, where A_{HT}(n) is the number of n X n half turn symmetric alternating sign matrices.
 * @author Gregory Morse
 */
public class A092374 extends PascalLoopNumerator {

  /** Construct the sequence. */
  public A092374() {
    super(4, 2);
  }
}
