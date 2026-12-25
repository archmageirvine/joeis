package irvine.oeis.a329;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A329027 The least missing digit in the primorial base expansion of n. Only significant digits are considered, as the leading zeros are ignored.
 * @author Gregory Morse
 */
public class A329027 extends LambdaSequence {

  /** Construct the sequence. */
  public A329027() {
    super(1, A329027::entry);
  }

  private static Z entry(final long n) {
    final Set<Z> d = new HashSet<>(PrimorialDigits.digits(Z.valueOf(n)));
    Z k = Z.ZERO;
    while (d.contains(k)) {
      k = k.add(1);
    }
    return k;
  }
}
