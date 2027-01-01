package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A156148 Numbers k such that prime(prime(k)) + 2 == 0 (mod prime(k)), where prime(p)=A000040(p) is the p-th prime.
 * @author Gregory Morse
 */
public class A156148 extends FilterSequence {

  /** Construct the sequence. */
  public A156148() {
    super(1, new A000027(), k -> {
      final Z p = Functions.PRIME.z(k);
      return Functions.PRIME.z(p).add(2).mod(p).isZero();
    });
  }
}
