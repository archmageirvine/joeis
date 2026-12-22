package irvine.oeis.a177;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A177233 a(n) = determinant of n X n circulant matrix whose first row consists of the first n positive cubes.
 * @author Gregory Morse
 */
public class A177233 extends LambdaSequence {

  /** Construct the sequence. */
  public A177233() {
    super(1, n -> CirculantDeterminant.powers(Math.toIntExact(n), 1, 3));
  }
}
