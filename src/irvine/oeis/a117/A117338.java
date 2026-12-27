package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InvertTransform;

/**
 * A117338 Row sums of triangle A117335.
 * @author Gregory Morse
 */
public class A117338 extends InvertTransform {

  /** Construct the sequence. */
  public A117338() {
    super(0, new LambdaSequence(n -> n == 0 ? Z.ZERO : Functions.FACTORIAL.z(n - 1).multiply(n + 1).multiply((n & 1) == 0 ? -1 : 1)));
  }
}
