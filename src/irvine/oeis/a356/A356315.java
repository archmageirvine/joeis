package irvine.oeis.a356;

import irvine.math.PrimorialCoprimeRounding;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356315 a(n) = 1 if n divides the least j &gt;= n such that n and A276086(j) are coprime, otherwise 0. Here A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A356315 extends LambdaSequence {

  /** Construct the sequence. */
  public A356315() {
    super(1, n -> PrimorialCoprimeRounding.round(Z.valueOf(n), true).mod(n) == 0 ? Z.ONE : Z.ZERO);
  }
}
