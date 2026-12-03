package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328766 Number of nonleading zeros in primorial base expansion of A276086(n).
 * @author Gregory Morse
 */
public class A328766 extends LambdaSequence {

  /** Construct the sequence. */
  public A328766() {
    super(0, n -> Z.valueOf(PrimorialBase.primorialBaseList(Functions.PRIMORIAL_BASE_EXP.z(n)).stream().filter(Z::isZero).count()));
  }
}
