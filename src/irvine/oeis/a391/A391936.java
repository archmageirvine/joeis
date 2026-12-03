package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.function.PrimorialResidues;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A391936 Pack the residues of A276086(n) into its primorial digit width.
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
