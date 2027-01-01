package irvine.oeis.a209;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A209800 Numbers n such that the concatenation of the distinct prime divisors of n is composite.
 * @author Gregory Morse
 */
public class A209800 extends FilterSequence {

  /** Construct the sequence. */
  public A209800() {
    super(1, new A000027(), n -> {
      final StringBuilder sb = new StringBuilder();
      for (final Z p : Jaguar.factor(n).toZArray()) {
        sb.append(p);
      }
      return sb.length() > 0 && !new Z(sb.toString()).isProbablePrime();
    });
  }
}
