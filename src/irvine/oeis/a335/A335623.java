package irvine.oeis.a335;

import irvine.oeis.FilterPositionSequence;

/**
 * A335623 Perimeters of integer-sided triangles such that the average of each pair of side lengths is prime.
 * @author Gregory Morse
 */
public class A335623 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A335623() {
    super(1, 1, new A335622(), k -> !k.isZero());
  }
}
