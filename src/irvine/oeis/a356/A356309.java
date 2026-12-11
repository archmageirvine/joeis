package irvine.oeis.a356;

import irvine.math.PrimorialCoprimeRounding;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356309 The least j &gt;= n such that n and A276086(j) are relatively prime, where A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A356309 extends LambdaSequence {

  /** Construct the sequence. */
  public A356309() {
    super(0, n -> PrimorialCoprimeRounding.round(Z.valueOf(n), true));
  }
}
