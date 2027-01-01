package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A130311 Maximal (or "lazy") Lucas representation of n. Binary system for representing integers using Lucas numbers (A000032) as a base.
 * @author Gregory Morse
 */
public class A130311 extends LambdaSequence {

  /** Construct the sequence. */
  public A130311() {
    super(0, n -> {
      // Use a high Lucas number only if the smaller ones cannot supply the sum.
      long r = n;
      int k = 2;
      Z capacity = Z.THREE;
      while (capacity.compareTo(Z.valueOf(n)) < 0) {
        capacity = capacity.add(Functions.LUCAS.z(k++));
      }
      Z digits = Z.ZERO;
      while (--k >= 2) {
        final Z l = Functions.LUCAS.z(k);
        capacity = capacity.subtract(l);
        if (capacity.compareTo(Z.valueOf(r)) < 0) {
          digits = digits.setBit(k);
          r -= l.longValueExact();
        }
      }
      // L(1) = 1 and L(0) = 2.
      return new Z(digits.add(2 * (r & 1) + r / 2).toString(2));
    });
  }
}
