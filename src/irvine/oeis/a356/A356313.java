package irvine.oeis.a356;

import irvine.math.PrimorialCoprimeRounding;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356313 a(n) = 1 if {the least k &gt;= n such that n and A276086(k) are coprime} is one of the primorial numbers (A002110), otherwise 0.
 * @author Gregory Morse
 */
public class A356313 extends LambdaSequence {

  /** Construct the sequence. */
  public A356313() {
    super(0, n -> Predicates.PRIMORIAL.is(PrimorialCoprimeRounding.round(Z.valueOf(n), true)) ? Z.ONE : Z.ZERO);
  }
}
