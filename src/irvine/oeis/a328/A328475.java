package irvine.oeis.a328;

import irvine.factor.util.PrimorialFactors;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328475 Convert the primorial base expansion of n into its prime product form, then divide by the largest primorial which divides that product: a(n) = A111701(A276086(n)).
 * primorial which divides that product: a(n) = A111701(A276086(n)).
 * @author Gregory Morse
 */
public class A328475 extends LambdaSequence {

  /** Construct the sequence. */
  public A328475() {
    super(0, n -> Functions.PRIMORIAL_BASE_EXP.z(n).divide(PrimorialFactors.dividingPrimorial(Z.valueOf(n))));
  }
}
