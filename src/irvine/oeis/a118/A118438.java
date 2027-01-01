package irvine.oeis.a118;

import irvine.oeis.triangle.Inverse;

/**
 * A118438 Triangle T, read by rows, equal to the matrix product T = H*C*H, where H is the self-inverse triangle A118433 and C is Pascal's triangle.
 * @author Gregory Morse
 */
public class A118438 extends Inverse {

  /** Construct the sequence. */
  public A118438() {
    super(0, new A118435());
  }
}
