package irvine.oeis.a301;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A301270 Number of labeled trees on n vertices containing two fixed non-adjacent edges.
 * @author Gregory Morse
 */
public class A301270 extends LambdaSequence {

  /** Construct the sequence. */
  public A301270() {
    super(4, n -> Z.valueOf(n).pow(Z.valueOf(n).subtract(4)).multiply(4));
  }
}
