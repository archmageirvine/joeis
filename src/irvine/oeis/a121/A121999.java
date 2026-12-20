package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A121999 Primes p such that p^2 divides Sierpinski number A014566((p-1)/2).
 * @author Georg Fischer
 */
public class A121999 extends FilterSequence {

  /** Construct the sequence. */
  public A121999() {
    super(1, new A000040().skip(1), p -> {
      final Z k = p.subtract(1).divide2();
      return k.modPow(k, p.square()).add(1).equals(p.square());
    });
  }
}
