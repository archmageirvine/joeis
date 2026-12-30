package irvine.oeis.a402;

import irvine.oeis.triangle.Inverse;

/**
 * A402031 Triangle read by rows: inverse of Sprugnoli array A402029.
 * @author Gregory Morse
 */
public class A402031 extends Inverse {

  /** Construct the sequence. */
  public A402031() {
    super(0, new A402029());
  }
}
