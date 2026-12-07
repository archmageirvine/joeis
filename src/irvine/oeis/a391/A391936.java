package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.function.PrimorialResidues;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A391936 a(n) = Sum_{i=1..A328404(n)} (A276086(n) mod prime(i))*A002110(i-1), where A276086 is the primorial base exp-function, and A328404(n) gives the length of A276086(n) in primorial base representation.
 * @author Gregory Morse
 */
public class A391936 extends LambdaSequence {

  /** Construct the sequence. */
  public A391936() {
    super(0, A391936::compute);
  }

  private static Z compute(final long n) {
    final Z word = Functions.PRIMORIAL_BASE_EXP.z(n);
    return PrimorialResidues.encode(PrimorialBase.primorialBaseList(word).size(), word);
  }
}
