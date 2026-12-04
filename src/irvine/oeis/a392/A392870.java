package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A392870 Multiplicative inverse of {n mod A117366(n)} in finite field F(A117366(n)), where A117366 gives the smallest prime greater than the largest prime dividing n.
 * @author Gregory Morse
 */
public class A392870 extends LambdaSequence {

  /** Construct the sequence. */
  public A392870() {
    super(1, n -> Z.valueOf(n).modInverse(A392865.modulus(Z.valueOf(n))));
  }
}
