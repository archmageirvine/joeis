package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319021 Next larger integer with same sum of digits in base 3 as n.
 * @author Gregory Morse
 */
public class A319021 extends LambdaSequence {

  /** Construct the sequence. */
  public A319021() {
    super(1, n -> {
      long k = n;
      int sum = 0;
      Z place = Z.ONE;
      while (true) {
        final long d = k % 3;
        sum += (int) d;
        k /= 3;
        place = place.multiply(3);
        if (d != 0 && k % 3 < 2) {
          // Carry one unit to the next position and pack the rest at the right.
          --sum;
          return place.multiply(k + 1).add(Z.THREE.pow(sum / 2).multiply(1 + sum % 2)).subtract(1);
        }
      }
    });
  }
}
