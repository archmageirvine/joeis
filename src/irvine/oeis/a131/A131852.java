package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A131852 Imaginary part of the function z defined in A131851.
 * @author Gregory Morse
 */
public class A131852 extends LambdaSequence {

  /** Construct the sequence. */
  public A131852() {
    super(0, k -> Z.valueOf(A131851.imaginary(k)));
  }
}
