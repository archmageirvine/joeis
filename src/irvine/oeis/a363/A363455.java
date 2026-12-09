package irvine.oeis.a363;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a025.A025487;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A363455 The number of distinct primorial numbers (A002110) larger than 1 in the representation of A025487(n) as a product of primorial numbers.
 * @author Gregory Morse
 */
public class A363455 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A363455() {
    super(new A025487(), A363455::distinctExponents);
  }

  private static Z distinctExponents(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Set<Integer> seen = new HashSet<>();
    for (final Z p : fs.toZArray()) {
      seen.add(fs.getExponent(p));
    }
    return Z.valueOf(seen.size());
  }
}
