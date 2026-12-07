package irvine.oeis.a274;

import irvine.oeis.SquareSpiralSpoke;

/**
 * A274928 West spoke of spiral in A274640.
 * @author Gregory Morse
 */
public class A274928 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A274928() {
    super(0, new A274640(), -1, 0, true);
  }
}
