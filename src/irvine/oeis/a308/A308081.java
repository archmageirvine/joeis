package irvine.oeis.a308;

import irvine.oeis.InverseSequence;

/**
 * A308081 Index positions of the points of a counterclockwise square spiral as described by A174344 and A274923 in a list of points with integer coordinates with primary sorting by radius and secondary sorting by polar angle as given by A305575 and A305576.
 * @author Gregory Morse
 */
public class A308081 extends InverseSequence {

  /** Construct the sequence. */
  public A308081() {
    super(1, 1, new A308080(), 0);
  }
}
