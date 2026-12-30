package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a018.A018252;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A141218 Write the n-th nonprime (A018252(n)) as a product of primes; decrease one copy of the largest prime by 1 and increase one copy of the smallest prime by 1, multiply the resulting numbers.
 * @author Gregory Morse
 */
public class A141218 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A141218() {
    super(1, new A018252(), n -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final Z lo = Functions.LPF.z(n);
      final Z hi = Functions.GPF.z(n);
      return n.divide(lo).divide(hi).multiply(lo.add(1)).multiply(hi.add(-1));
    });
  }
}
