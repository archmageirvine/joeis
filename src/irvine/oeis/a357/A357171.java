package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A357171 a(n) is the number of divisors of n whose digits are in strictly increasing order (A009993).
 * @author Gregory Morse
 */
public class A357171 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A357171() {
    super(1, Z.ZERO, Z::add, (n, d) -> {
      long k = d.longValueExact();
      long last = 10;
      while (k != 0) {
        if (k % 10 >= last) {
          return Z.ZERO;
        }
        last = k % 10;
        k /= 10;
      }
      return Z.ONE;
    });
  }
}
