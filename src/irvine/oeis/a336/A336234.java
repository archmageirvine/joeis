package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A336234 Edge length of 'Prime squares': sum the four numbers at the corners of a square drawn on a diagonally numbered 2D board, with 1 at the corner of the square. The sequence gives the size of the square such that the sum is a prime number.
 * @author Gregory Morse
 */
public class A336234 extends FilterSequence {

  /** Construct the sequence. */
  public A336234() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> n.square().multiply(3).add(n.multiply(4)).add(4).isProbablePrime());
  }
}
