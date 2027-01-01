package irvine.oeis.a118;

import irvine.oeis.a117.A117270;

/**
 * A118441 Triangle L, read by rows, equal to the matrix log of A118435, with the property that L^2 consists of a single diagonal (two rows down from the main diagonal).
 * @author Gregory Morse
 */
public class A118441 extends A117270 {

  /** Construct the sequence. */
  public A118441() {
    super(new A118435());
  }
}
