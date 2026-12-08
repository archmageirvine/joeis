package irvine.oeis.a274;

import irvine.oeis.SquareSpiralSpoke;

/**
 * A274925 Northeast spoke of spiral in A274640.
 * @author Gregory Morse
 */
public class A274925 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A274925() {
    super(0, new A274640(), 1, 1, true);
  }
}
