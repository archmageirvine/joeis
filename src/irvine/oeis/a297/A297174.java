package irvine.oeis.a297;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a101.A101296;

/**
 * A297174 An auxiliary sequence for computing A300250. See comments and examples.
 * @author Gregory Morse
 */
public class A297174 extends Sequence1 {

  private final DirectSequence mSignature = DirectSequence.create(new A101296());
  private long mN = 0;

  @Override
  public Z next() {
    final Z[] divisors = Jaguar.factor(++mN).divisors();
    Arrays.sort(divisors);
    Z result = Z.ZERO;
    int bit = -1;
    for (int k = 1; k < divisors.length; ++k) {
      bit += mSignature.a(divisors[k]).intValueExact() - 1;
      result = result.setBit(bit);
    }
    return result;
  }
}
