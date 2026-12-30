package irvine.oeis.a259;

import irvine.math.predicate.Predicates;

/**
 * A259429 With a(1) = 1, a(n) is the smallest number not already in the sequence such that the arithmetic mean of two neighboring terms is a cube.
 * @author Gregory Morse
 */
public class A259429 extends A259260 {

  /** Construct the sequence. */
  public A259429() {
    super(15, Predicates.CUBE::is);
  }
}
