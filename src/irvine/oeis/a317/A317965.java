package irvine.oeis.a317;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A317965 Representation numbers (or theta series) for either one of Schiemann's pair of four-dimensional positive definite quadratic forms with the same representation numbers.
 * @author Gregory Morse
 */
public class A317965 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A317965() {
    super(new long[][] {
      {4, 2, 0, 1},
      {2, 8, 3, 1},
      {0, 3, 10, 5},
      {1, 1, 5, 10}
    }, 2);
  }
}
