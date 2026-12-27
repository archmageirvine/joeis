package irvine.oeis.a389;

import java.util.Set;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005843;

/**
 * A389859 Totient numbers k such that A014197(k) divides A215240(k).
 * @author Gregory Morse
 */
public class A389859 extends FilterSequence {

  /** Construct the sequence. */
  public A389859() {
    super(1, new A005843().skip(1), n -> {
      final Set<Z> preimages = InverseEuler.inversePhi(n);
      return !preimages.isEmpty() && preimages.stream().reduce(Z.ZERO, Z::add).mod(preimages.size()) == 0;
    });
  }
}
