package irvine.oeis.a328;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A328625 In primorial base representation of n, multiply all other digits except the least significant with 1+{their right hand side neighbor}, and reduce each modulo prime(k) (with k &gt; 1) to get a new digit for the position k (the least significant digit stays as it is), then convert back to decimal.
 * @author Gregory Morse
 */
public class A328625 extends LambdaSequence {

  /** Construct the sequence. */
  public A328625() {
    super(0, A328625::entry);
  }

  private static Z entry(final long n) {
    final List<Z> d = new ArrayList<>(PrimorialDigits.digits(Z.valueOf(n)));
    for (int k = 0; k + 1 < d.size(); ++k) {
      d.set(k, d.get(k).multiply(d.get(k + 1).add(1)).mod(Functions.PRIME.z(d.size() - k)));
    }
    return PrimorialDigits.value(d);
  }
}
