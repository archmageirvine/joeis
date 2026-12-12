package irvine.oeis.a356;

import irvine.math.PrimorialCoprimeRounding;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356303 The least k &gt;= 0 such that n and A276086(n-k) are relatively prime, where A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A356303 extends LambdaSequence {

  /** Construct the sequence. */
  public A356303() {
    super(0, n -> Z.valueOf(n).subtract(PrimorialCoprimeRounding.round(Z.valueOf(n), false)));
  }
}
