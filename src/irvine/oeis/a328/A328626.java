package irvine.oeis.a328;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A328626 Inverse permutation to A328625.
 * @author Gregory Morse
 */
public class A328626 extends LambdaSequence {

  /** Construct the sequence. */
  public A328626() {
    super(0, A328626::entry);
  }

  private static Z entry(final long n) {
    final List<Z> digits = new ArrayList<>(PrimorialDigits.digits(Z.valueOf(n)));
    for (int k = digits.size() - 2; k >= 0; --k) {
      final Z prime = Functions.PRIME.z(digits.size() - k);
      digits.set(k, digits.get(k).multiply(digits.get(k + 1).add(1).modInverse(prime)).mod(prime));
    }
    return PrimorialDigits.value(digits);
  }
}
