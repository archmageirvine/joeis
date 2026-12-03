package irvine.oeis.a329;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329030 The least missing nonzero digit in the primorial base expansion of A276086(n).
 * @author Gregory Morse
 */
public class A329030 extends LambdaSequence {

  /** Construct the sequence. */
  public A329030() {
    super(0, A329030::compute);
  }

  private static Z compute(final long n) {
    final Set<Z> digits = new HashSet<>(PrimorialBase.primorialBaseList(Functions.PRIMORIAL_BASE_EXP.z(n)));
    Z k = Z.ONE;
    while (digits.contains(k)) {
      k = k.add(1);
    }
    return k;
  }
}
