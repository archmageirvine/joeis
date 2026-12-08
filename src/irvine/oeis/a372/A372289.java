package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a371.CollatzBinaryExpansion;

/**
 * A372289 a(n) = n*2^e + (4^e - 1)/3, where e is the 2-adic valuation of n.
 * @author Gregory Morse
 */
public class A372289 extends LambdaSequence {

  /** Construct the sequence. */
  public A372289() {
    super(1, k -> CollatzBinaryExpansion.stretch(Z.valueOf(k)));
  }
}
