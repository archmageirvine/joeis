package irvine.oeis.a356;

import irvine.math.PrimorialCoprimeRounding;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356302 The least k &gt;= 0 such that n and A276086(n+k) are relatively prime, where A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A356302 extends LambdaSequence {

  /** Construct the sequence. */
  public A356302() {
    super(0, n -> PrimorialCoprimeRounding.round(Z.valueOf(n), true).subtract(n));
  }
}
